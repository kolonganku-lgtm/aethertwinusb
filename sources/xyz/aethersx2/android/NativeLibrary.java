package xyz.aethersx2.android;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.CombinedVibration;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.util.Log;
import android.view.Surface;
import android.widget.Toast;
import e3.i0;
import e3.k;
import e3.k0;
import e3.l0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.CRC32;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class NativeLibrary {
    public static final int DISPLAY_ALIGNMENT_CENTER = 1;
    public static final int DISPLAY_ALIGNMENT_RIGHT_OR_BOTTOM = 2;
    public static final int DISPLAY_ALIGNMENT_TOP_OR_LEFT = 0;
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();
    public static final int LIMITER_MODE_NOMINAL = 0;
    public static final int LIMITER_MODE_SLOWMO = 2;
    public static final int LIMITER_MODE_TURBO = 1;
    public static final int LIMITER_MODE_UNLIMITED = 3;
    private static final int MAX_VIBRATION_INTENSITY = 255;
    public static final int PAD_VIBRATION_CAPABILITIES_LARGE_SMALL_MOTORS = 1;
    public static final int PAD_VIBRATION_CAPABILITIES_NO_VIBRATION = 0;
    public static final int PAD_VIBRATION_CAPABILITIES_SINGLE_MOTOR = 2;
    private static String mDataDirectory = null;
    private static EmulationActivity mEmulationActivity = null;
    private static i0 mEmulationThread = null;
    private static l0 mGameInfo = null;
    private static boolean mInitialized = false;
    private static MainActivity mMainActivity;
    private static ExecutorService mVibrationExecutor;
    private static VibrationEffect[] mVibrationIntensityEffects;

    public static class InputDeviceInfo {
        public String descriptor;
        public Object vibratorManager;
        public Vibrator[] vibrators;
    }

    static {
        System.loadLibrary("emucore");
        mVibrationIntensityEffects = new VibrationEffect[MAX_VIBRATION_INTENSITY];
        int i3 = 0;
        while (i3 < MAX_VIBRATION_INTENSITY) {
            int i4 = i3 + 1;
            mVibrationIntensityEffects[i3] = VibrationEffect.createOneShot(1000L, i4);
            i3 = i4;
        }
    }

    public static native void addKeyedOSDMessage(String str, String str2, float f4);

    public static native void addOSDMessage(String str, float f4);

    public static boolean addPatch(String str, String str2) {
        return appendPatches(String.format("// %s\n%s\n", str, str2));
    }

    public static boolean appendPatches(String str) {
        l0 gameInfo = getGameInfo();
        Path pathA = gameInfo != null ? gameInfo.a() : null;
        if (pathA == null) {
            return false;
        }
        try {
            byte[] allBytes = Files.readAllBytes(pathA);
            if (allBytes.length > 0) {
                String str2 = new String(allBytes, StandardCharsets.UTF_8);
                try {
                    if (!str2.endsWith("\n")) {
                        str2 = str2 + "\n";
                    }
                    if (str.endsWith("\n")) {
                        str = str2 + str;
                    } else {
                        str = str2 + str + "\n";
                    }
                } catch (Exception unused) {
                    str = str2;
                }
            }
        } catch (Exception unused2) {
        }
        try {
            Files.write(pathA, str.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            return true;
        } catch (Exception unused3) {
            Toast.makeText(getContext(), "Failed to save new patch data.", 1).show();
            return false;
        }
    }

    public static native void applySettings();

    private static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            int i4 = bArr[i3] & 255;
            int i5 = i3 * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i5] = cArr2[i4 >>> 4];
            cArr[i5 + 1] = cArr2[i4 & 15];
        }
        return new String(cArr);
    }

    public static native void changeDisc(String str);

    public static native void changeSurface(Surface surface, int i3, int i4);

    public static synchronized void clearMainActivity(MainActivity mainActivity) {
        if (mMainActivity == mainActivity) {
            mMainActivity = null;
        }
    }

    private static synchronized void clearState() {
        mEmulationThread = null;
        mEmulationActivity = null;
        mGameInfo = null;
    }

    public static native boolean createMemoryCard(String str, int i3, int i4);

    public static boolean deletePatches() {
        l0 gameInfo = getGameInfo();
        Path pathA = gameInfo != null ? gameInfo.a() : null;
        if (pathA == null) {
            return false;
        }
        File file = new File(pathA.toString());
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    private static synchronized void gameChanged(String str, String str2, String str3, int i3) {
        GameListEntry gameListEntry;
        l0 l0Var = mGameInfo;
        if (l0Var != null && Objects.equals(str, l0Var.f3643a) && mGameInfo.f3647e == i3) {
            return;
        }
        String coverPath = null;
        if (str != null && (gameListEntry = getGameListEntry(str)) != null) {
            coverPath = gameListEntry.getCoverPath();
        }
        mGameInfo = new l0(str, str2, str3, i3, coverPath);
    }

    public static native MemoryCardInfo[] getAvailableMemoryCards(boolean z3);

    public static native String getBIOSDescription(String str);

    public static synchronized Context getContext() {
        EmulationActivity emulationActivity = mEmulationActivity;
        if (emulationActivity != null) {
            return emulationActivity;
        }
        return mMainActivity;
    }

    public static String getDataDirectory() {
        return mDataDirectory;
    }

    public static native String getDriverInfo();

    public static synchronized EmulationActivity getEmulationActivity() {
        return mEmulationActivity;
    }

    public static native String getFullScmVersion();

    public static synchronized l0 getGameInfo() {
        return mGameInfo;
    }

    public static native GameListEntry[] getGameListEntries();

    public static native GameListEntry getGameListEntry(String str);

    public static String getGameSettingsPath(int i3) {
        return Paths.get(mDataDirectory, "gamesettings", String.format("%08X.ini", Integer.valueOf(i3))).toAbsolutePath().toString();
    }

    public static native HotkeyInfo[] getHotkeyInfoList();

    public static native MemoryCardInfo getMemoryCardInfo(String str);

    public static String getMemoryCardPath(int i3) {
        return Paths.get(mDataDirectory, "memcards", String.format("Mcd%03d.ps2", Integer.valueOf(i3))).toAbsolutePath().toString();
    }

    public static native String[] getPadBindNames(String str);

    public static native int getPadVibrationCapabilities(String str);

    public static native String getPathForSerialAndCRC(String str, int i3);

    public static Path getPnachPath(int i3) {
        return Paths.get(mDataDirectory, "cheats", String.format("%08X.pnach", Integer.valueOf(i3))).toAbsolutePath();
    }

    public static Path getSaveStateDirectory() {
        return Paths.get(mDataDirectory, "sstates");
    }

    public static Path getSaveStatePath(String str, int i3, int i4) {
        return Paths.get(mDataDirectory, "sstates", String.format("%s (%08X).%02d.p2s", str, Integer.valueOf(i3), Integer.valueOf(i4))).toAbsolutePath();
    }

    public static native String getScmVersion();

    public static String[] getSignatures(Context context) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr == null) {
                return null;
            }
            String[] strArr = new String[signatureArr.length];
            for (int i3 = 0; i3 < signatureArr.length; i3++) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                messageDigest.update(signatureArr[i3].toByteArray());
                strArr[i3] = bytesToHex(messageDigest.digest());
            }
            return strArr;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    private static ExecutorService getVibrationExecutor() {
        if (mVibrationExecutor == null) {
            mVibrationExecutor = Executors.newSingleThreadExecutor();
        }
        return mVibrationExecutor;
    }

    public static native void handleControllerAxisEvent(int i3, int i4, float f4);

    public static native void handleControllerButtonEvent(int i3, int i4, boolean z3);

    public static native boolean hasAnyBindingsForControllerButton(int i3, int i4);

    public static synchronized boolean hasEmulationThread() {
        return mEmulationThread != null;
    }

    public static native boolean hasValidRenderSurface();

    public static boolean importBIOS(Context context, Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[524288];
                do {
                    int i3 = inputStreamOpenInputStream.read(bArr);
                    if (i3 <= 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        CRC32 crc32 = new CRC32();
                        crc32.update(byteArray);
                        String str = String.format("%08X.bin", Long.valueOf(crc32.getValue()));
                        File file = new File(Paths.get(getDataDirectory(), "bios", str).toString());
                        if (file.exists()) {
                            Toast.makeText(context, R.string.main_activity_invalid_error, 1).show();
                            return false;
                        }
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            fileOutputStream.write(byteArray);
                            fileOutputStream.close();
                            Toast.makeText(context, String.format("%s imported", str), 1).show();
                            return true;
                        } catch (IOException e4) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(context);
                            StringBuilder sbA = android.support.v4.media.b.a("Failed to write BIOS image: ");
                            sbA.append(e4.getMessage());
                            builder.setMessage(sbA.toString()).setPositiveButton("OK", e3.d.f3582t).create().show();
                            return false;
                        }
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                } while (byteArrayOutputStream.size() <= 8388608);
                throw new IOException("BIOS image too large");
            } catch (IOException unused) {
                new AlertDialog.Builder(context).setMessage(R.string.main_activity_bios_image_too_large).setPositiveButton("OK", e3.d.f3581s).create().show();
                return false;
            }
        } catch (FileNotFoundException unused2) {
            Toast.makeText(context, "Failed to open BIOS image", 1).show();
            return false;
        }
    }

    public static boolean importPatches(Uri uri) {
        String stringFromUri = FileHelper.readStringFromUri(getContext(), uri, 1048576);
        if (stringFromUri != null) {
            return appendPatches(stringFromUri);
        }
        Toast.makeText(getContext(), "Failed to read patch data for import.", 1).show();
        return false;
    }

    private static native boolean initialize(Context context, String str, String str2, String str3);

    public static boolean initializeOnce(Context context) {
        if (mInitialized) {
            return true;
        }
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getDataDir();
        }
        mDataDirectory = externalFilesDir.getAbsolutePath();
        if (!initialize(context, mDataDirectory, context.getCacheDir().getAbsolutePath(), String.format("%s %s", Build.MANUFACTURER, Build.DEVICE))) {
            return false;
        }
        mInitialized = true;
        return true;
    }

    public static native boolean isBIOSAvailable();

    public static native boolean isVMPaused();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$importBIOS$5(DialogInterface dialogInterface, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$importBIOS$6(DialogInterface dialogInterface, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reportErrorAsync$0(String str, String str2, k kVar) {
        if (str != null && str2 != null) {
            str2 = String.format("%s\n%s", str, str2);
        } else if (str2 == null) {
            str2 = null;
        }
        if (str2 != null) {
            Toast.makeText(kVar, str2, 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setManagedVibratorIntensity$3(Vibrator vibrator, Vibrator vibrator2) {
        if (vibrator != null) {
            vibrator.cancel();
        }
        if (vibrator2 != null) {
            vibrator2.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setManagedVibratorIntensity$4(int i3, int i4, Vibrator vibrator, Vibrator vibrator2, Object obj) {
        if (i3 == 0 && i4 == 0) {
            getVibrationExecutor().submit(new e3.h(vibrator, vibrator2));
            return;
        }
        CombinedVibration.ParallelCombination parallelCombinationStartParallel = CombinedVibration.startParallel();
        if (vibrator != null) {
            if (i3 > 0) {
                parallelCombinationStartParallel.addVibrator(vibrator.getId(), mVibrationIntensityEffects[i3 - 1]);
            } else {
                vibrator.cancel();
            }
        }
        if (vibrator2 != null) {
            if (i4 > 0) {
                parallelCombinationStartParallel.addVibrator(vibrator2.getId(), mVibrationIntensityEffects[i4 - 1]);
            } else {
                vibrator2.cancel();
            }
        }
        ((VibratorManager) obj).vibrate(parallelCombinationStartParallel.combine());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setVibratorIntensity$2(Vibrator vibrator, int i3) {
        vibrator.vibrate(mVibrationIntensityEffects[i3 - 1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showPauseMenu$7() {
        mEmulationActivity.A();
    }

    public static native void loadStateSlot(int i3);

    public static native String lookupGameNameBySerial(String str);

    public static native void pauseVM(boolean z3);

    public static byte[] readPackageFile(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str, 2);
            try {
                int iAvailable = inputStreamOpen.available();
                byte[] bArr = new byte[iAvailable];
                if (inputStreamOpen.read(bArr) != iAvailable) {
                    inputStreamOpen.close();
                    return null;
                }
                inputStreamOpen.close();
                return bArr;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static String readPackageFileToString(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str, 2);
            try {
                char[] cArr = new char[1024];
                StringBuilder sb = new StringBuilder();
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, "UTF-8");
                while (true) {
                    int i3 = inputStreamReader.read(cArr, 0, 1024);
                    if (i3 <= 0) {
                        break;
                    }
                    sb.append(cArr, 0, i3);
                    return null;
                }
                String string = sb.toString();
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return string;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static native void refreshGameList(boolean z3, AndroidProgressCallback androidProgressCallback);

    public static native void reloadGameSettings();

    public static native void reloadPatches();

    public static synchronized void reportErrorAsync(String str, String str2) {
        k kVar = mEmulationActivity;
        if (kVar == null) {
            kVar = mMainActivity;
        }
        if (kVar == null) {
            return;
        }
        kVar.runOnUiThread(new e3.i(str, str2, kVar));
    }

    public static native void resetVM();

    public static native void runVMThread(Context context, String str, boolean z3, String str2);

    public static native void saveStateSlot(int i3);

    public static native void setDefaultSettings(boolean z3);

    public static native void setDefaultSettingsToIni(String str, boolean z3);

    public static native void setDisplayAlignment(int i3);

    public static native void setInputDevices(InputDeviceInfo[] inputDeviceInfoArr);

    public static synchronized void setMainActivity(MainActivity mainActivity) {
        mMainActivity = mainActivity;
    }

    public static synchronized void setManagedVibratorIntensity(final Object obj, final Vibrator vibrator, final int i3, final Vibrator vibrator2, final int i4) {
        if (Build.VERSION.SDK_INT >= 31) {
            getVibrationExecutor().submit(new Runnable() { // from class: e3.a1
                @Override // java.lang.Runnable
                public final void run() {
                    NativeLibrary.lambda$setManagedVibratorIntensity$4(i3, i4, vibrator, vibrator2, obj);
                }
            });
            return;
        }
        if (vibrator != null) {
            setVibratorIntensity(vibrator, i3);
        }
        if (vibrator2 != null) {
            setVibratorIntensity(vibrator2, i4);
        }
    }

    public static native void setPadValue(int i3, int i4, float f4);

    public static synchronized void setVibratorIntensity(Vibrator vibrator, int i3) {
        try {
            if (i3 <= 0 || i3 > MAX_VIBRATION_INTENSITY) {
                getVibrationExecutor().submit(new k0(vibrator));
            } else {
                getVibrationExecutor().submit(new e3.g(vibrator, i3));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void showPauseMenu() {
        EmulationActivity emulationActivity = mEmulationActivity;
        if (emulationActivity != null) {
            emulationActivity.runOnUiThread(new Runnable() { // from class: e3.b1
                @Override // java.lang.Runnable
                public final void run() {
                    NativeLibrary.lambda$showPauseMenu$7();
                }
            });
        }
    }

    public static synchronized void startEmulationThread(EmulationActivity emulationActivity, String str, boolean z3, String str2) {
        mEmulationActivity = emulationActivity;
        int i3 = i0.f3621i;
        Log.i("EmulationThread", String.format("Starting emulation thread (%s)...", str));
        i0 i0Var = new i0(emulationActivity, str, z3, str2);
        i0Var.start();
        mEmulationThread = i0Var;
    }

    public static void stopEmulationThread() {
        i0 i0Var = mEmulationThread;
        if (i0Var == null) {
            return;
        }
        synchronized (i0Var) {
            i0Var.f3625g = false;
        }
        stopVMThreadLoop();
        try {
            i0Var.join();
        } catch (InterruptedException e4) {
            StringBuilder sbA = android.support.v4.media.b.a("join() interrupted: ");
            sbA.append(e4.getMessage());
            Log.i("EmulationThread", sbA.toString());
        }
        clearState();
    }

    public static native void stopVMThreadLoop();

    public static native void toggleLimiterMode(int i3);

    public static native void toggleSoftwareRenderer();

    public static byte[] readPackageFile(String str) {
        return readPackageFile(getContext(), str);
    }

    public static String readPackageFileToString(String str) {
        return readPackageFileToString(getContext(), str);
    }
}
