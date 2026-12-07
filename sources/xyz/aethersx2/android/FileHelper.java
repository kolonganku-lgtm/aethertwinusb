package xyz.aethersx2.android;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.storage.StorageManager;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileHelper {
    public static final int FILESYSTEM_FILE_ATTRIBUTE_COMPRESSED = 4;
    public static final int FILESYSTEM_FILE_ATTRIBUTE_DIRECTORY = 1;
    public static final int FILESYSTEM_FILE_ATTRIBUTE_READ_ONLY = 2;
    public static final int FILESYSTEM_FIND_FILES = 16;
    public static final int FILESYSTEM_FIND_FOLDERS = 8;
    public static final int FILESYSTEM_FIND_HIDDEN_FILES = 4;
    public static final int FILESYSTEM_FIND_KEEP_ARRAY = 32;
    public static final int FILESYSTEM_FIND_RECURSIVE = 1;
    public static final int FILESYSTEM_FIND_RELATIVE_PATHS = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f5006c = {"document_id", "_display_name", "mime_type", "_size", "last_modified"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f5007d = {"mime_type", "_size", "last_modified"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f5008e = {"_display_name"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f5009f = {"document_id", "_display_name"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f5011b;

    public static class FindResult {
        public int flags;
        public long modifiedTime;
        public String name;
        public String relativeName;
        public long size;

        public FindResult(String str, String str2, long j3, long j4, int i3) {
            this.relativeName = str;
            this.name = str2;
            this.size = j3;
            this.modifiedTime = j4;
            this.flags = i3;
        }
    }

    public static class StatResult {
        public int flags;
        public long modifiedTime;
        public long size;

        public StatResult(long j3, long j4, int i3) {
            this.size = j3;
            this.modifiedTime = j4;
            this.flags = i3;
        }
    }

    public FileHelper(Context context) {
        this.f5010a = context;
        this.f5011b = context.getContentResolver();
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static String b(String str, Context context) {
        if (str == null) {
            return null;
        }
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            Class<?> cls = Class.forName("android.os.storage.StorageVolume");
            Method method = storageManager.getClass().getMethod("getVolumeList", new Class[0]);
            Method method2 = cls.getMethod("getUuid", new Class[0]);
            Method method3 = cls.getMethod("getPath", new Class[0]);
            Method method4 = cls.getMethod("isPrimary", new Class[0]);
            Object objInvoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(objInvoke);
            for (int i3 = 0; i3 < length; i3++) {
                Object obj = Array.get(objInvoke, i3);
                String str2 = (String) method2.invoke(obj, new Object[0]);
                if (((Boolean) method4.invoke(obj, new Object[0])).booleanValue() && "primary".equals(str)) {
                    return (String) method3.invoke(obj, new Object[0]);
                }
                if (str2 != null && str2.equals(str)) {
                    return (String) method3.invoke(obj, new Object[0]);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static boolean deleteFileAtUri(Context context, Uri uri) {
        try {
            if (uri.getScheme() != "file") {
                return context.getContentResolver().delete(uri, null, null) > 0;
            }
            File file = new File(uri.getPath());
            if (file.isFile()) {
                return file.delete();
            }
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public static String getDocumentNameFromUri(Context context, Uri uri) throws Throwable {
        Cursor cursorQuery;
        ?? r3 = 0;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_display_name");
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    cursorQuery.close();
                    return string;
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r3 = context;
                if (r3 != 0) {
                    r3.close();
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
    }

    public static String getFileNameForPath(String str) {
        if (str.startsWith("content:/") || str.startsWith("file:/")) {
            try {
                String lastPathSegment = Uri.parse(str).getLastPathSegment();
                if (lastPathSegment != null) {
                    str = lastPathSegment;
                }
            } catch (Exception unused) {
            }
        }
        int iLastIndexOf = str.lastIndexOf(47);
        return (iLastIndexOf <= 0 || iLastIndexOf >= str.length() + (-1)) ? str : str.substring(iLastIndexOf + 1);
    }

    public static String getFullPathFromTreeUri(Uri uri, Context context) {
        if (uri == null) {
            return null;
        }
        String[] strArrSplit = DocumentsContract.getTreeDocumentId(uri).split(":");
        String strB = b(strArrSplit.length > 0 ? strArrSplit[0] : null, context);
        if (strB == null) {
            return File.separator;
        }
        String str = File.separator;
        if (strB.endsWith(str)) {
            strB = strB.substring(0, strB.length() - 1);
        }
        String[] strArrSplit2 = DocumentsContract.getTreeDocumentId(uri).split(":");
        String strSubstring = (strArrSplit2.length < 2 || strArrSplit2[1] == null) ? str : strArrSplit2[1];
        if (strSubstring.endsWith(str)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (strSubstring.length() > 0) {
            return strSubstring.startsWith(str) ? i.f.a(strB, strSubstring) : b0.c.a(strB, str, strSubstring);
        }
        return strB;
    }

    public static String getFullPathFromUri(Uri uri, Context context) {
        String str;
        String strSubstring = null;
        if (uri == null) {
            return null;
        }
        try {
            String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
            str = strArrSplit.length > 0 ? strArrSplit[0] : null;
        } catch (Exception unused) {
        }
        String strB = b(str, context);
        if (strB == null) {
            return File.separator;
        }
        String str2 = File.separator;
        if (strB.endsWith(str2)) {
            strB = strB.substring(0, strB.length() - 1);
        }
        try {
            String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
            strSubstring = (strArrSplit2.length < 2 || strArrSplit2[1] == null) ? str2 : strArrSplit2[1];
        } catch (Exception unused2) {
        }
        String str3 = File.separator;
        if (strSubstring.endsWith(str3)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (strSubstring.length() > 0) {
            return strSubstring.startsWith(str3) ? i.f.a(strB, strSubstring) : b0.c.a(strB, str3, strSubstring);
        }
        return strB;
    }

    public static boolean isTreeUri(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        return pathSegments.size() >= 2 && pathSegments.get(0).equals("tree");
    }

    public static Bitmap loadBitmapFromUri(Context context, Uri uri) {
        try {
            return Build.VERSION.SDK_INT >= 28 ? ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), uri)) : MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public static byte[] readBytesFromUri(Context context, Uri uri, int i3) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[524288];
                while (true) {
                    int i4 = inputStreamOpenInputStream.read(bArr);
                    if (i4 <= 0) {
                        inputStreamOpenInputStream.close();
                        if (byteArrayOutputStream.size() == 0) {
                            return null;
                        }
                        return byteArrayOutputStream.toByteArray();
                    }
                    byteArrayOutputStream.write(bArr, 0, i4);
                    if (i3 > 0 && byteArrayOutputStream.size() > i3) {
                        return null;
                    }
                }
            } catch (IOException e4) {
                e4.printStackTrace();
                return null;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static String readStringFromUri(Context context, Uri uri, int i3) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            StringBuilder sb = new StringBuilder();
            char[] cArr = new char[1024];
            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, Charset.forName(StandardCharsets.UTF_8.name()));
            do {
                int i4 = inputStreamReader.read(cArr);
                if (i4 <= 0) {
                    inputStreamOpenInputStream.close();
                    if (sb.length() == 0) {
                        return null;
                    }
                    return sb.toString();
                }
                sb.append(cArr, 0, i4);
            } while (sb.length() <= i3);
            return null;
        } catch (FileNotFoundException | IOException unused) {
            return null;
        }
    }

    public static boolean writeBytesToUri(Context context, Uri uri, byte[] bArr) {
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
            if (bArr == null || bArr.length <= 0) {
                return true;
            }
            try {
                outputStreamOpenOutputStream.write(bArr);
                outputStreamOpenOutputStream.close();
                return true;
            } catch (IOException e4) {
                e4.printStackTrace();
                return false;
            }
        } catch (FileNotFoundException e5) {
            e5.printStackTrace();
            return false;
        }
    }

    public final void a(Uri uri, String str, int i3, ArrayList<FindResult> arrayList) {
        try {
            Cursor cursorQuery = this.f5011b.query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, str), f5006c, null, null, null);
            cursorQuery.getCount();
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(2);
                    String string2 = cursorQuery.getString(0);
                    Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, string2);
                    long j3 = cursorQuery.getLong(3);
                    long j4 = cursorQuery.getLong(4);
                    if ("vnd.android.document/directory".equals(string)) {
                        if ((i3 & 8) != 0) {
                            arrayList.add(new FindResult(string2, uriBuildDocumentUriUsingTree.toString(), j3, j4, 1));
                        }
                        if ((i3 & 1) != 0) {
                            a(uri, string2, i3, arrayList);
                        }
                    } else if ((i3 & 16) != 0) {
                        arrayList.add(new FindResult(string2, uriBuildDocumentUriUsingTree.toString(), j3, j4, 0));
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            cursorQuery.close();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    public FindResult[] findFiles(String str, int i3) {
        try {
            Uri uri = Uri.parse(str);
            String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
            ArrayList<FindResult> arrayList = new ArrayList<>();
            a(uri, treeDocumentId, i3, arrayList);
            if (arrayList.isEmpty()) {
                return null;
            }
            FindResult[] findResultArr = new FindResult[arrayList.size()];
            arrayList.toArray(findResultArr);
            return findResultArr;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public String getDisplayNameForURIPath(String str) {
        try {
            Cursor cursorQuery = this.f5011b.query(Uri.parse(str), f5008e, null, null, null);
            if (cursorQuery.getCount() != 0 && cursorQuery.moveToNext()) {
                return cursorQuery.getString(0);
            }
            return null;
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    @SuppressLint({"Range"})
    public String getFileName(Context context, Uri uri) {
        String string = null;
        if (uri.getScheme().equals("content")) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
        }
        if (string != null) {
            return string;
        }
        String path = uri.getPath();
        int iLastIndexOf = path.lastIndexOf(47);
        return iLastIndexOf != -1 ? path.substring(iLastIndexOf + 1) : path;
    }

    public String getRelativePathForURIPath(String str, String str2) {
        String documentId;
        try {
            Uri uriBuildTreeDocumentUri = Uri.parse(str);
            if (DocumentsContract.isDocumentUri(this.f5010a, uriBuildTreeDocumentUri)) {
                String lastPathSegment = uriBuildTreeDocumentUri.getLastPathSegment();
                int iLastIndexOf = lastPathSegment.lastIndexOf(47);
                if (iLastIndexOf < 0) {
                    iLastIndexOf = lastPathSegment.lastIndexOf(58);
                }
                if (iLastIndexOf < 0) {
                    return null;
                }
                documentId = lastPathSegment.substring(0, iLastIndexOf);
                uriBuildTreeDocumentUri = isTreeUri(uriBuildTreeDocumentUri) ? DocumentsContract.buildTreeDocumentUri(uriBuildTreeDocumentUri.getAuthority(), DocumentsContract.getTreeDocumentId(uriBuildTreeDocumentUri)) : DocumentsContract.buildTreeDocumentUri(uriBuildTreeDocumentUri.getAuthority(), documentId);
            } else {
                documentId = DocumentsContract.getDocumentId(uriBuildTreeDocumentUri);
            }
            Cursor cursorQuery = this.f5011b.query(DocumentsContract.buildChildDocumentsUriUsingTree(uriBuildTreeDocumentUri, documentId), f5009f, null, null, null);
            cursorQuery.getCount();
            while (cursorQuery.moveToNext()) {
                try {
                    if (cursorQuery.getString(1).equalsIgnoreCase(str2)) {
                        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uriBuildTreeDocumentUri, cursorQuery.getString(0));
                        cursorQuery.close();
                        return uriBuildDocumentUriUsingTree.toString();
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            cursorQuery.close();
            return null;
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public int openURIAsFileDescriptor(String str, String str2) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f5011b.openFileDescriptor(Uri.parse(str), str2);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return -1;
            }
            return parcelFileDescriptorOpenFileDescriptor.detachFd();
        } catch (Exception unused) {
            return -1;
        }
    }

    public StatResult statFile(String str) {
        try {
            Cursor cursorQuery = this.f5011b.query(Uri.parse(str), f5007d, null, null, null);
            if (cursorQuery.getCount() <= 0 || !cursorQuery.moveToNext()) {
                return null;
            }
            return new StatResult(cursorQuery.getLong(1), cursorQuery.getLong(2), "vnd.android.document/directory".equals(cursorQuery.getString(0)) ? 1 : 0);
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
