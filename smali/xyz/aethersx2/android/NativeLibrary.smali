###### Class xyz.aethersx2.android.NativeLibrary (xyz.aethersx2.android.NativeLibrary)
.class public Lxyz/aethersx2/android/NativeLibrary;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/NativeLibrary$InputDeviceInfo;
    }
.end annotation


# static fields
.field public static final DISPLAY_ALIGNMENT_CENTER:I = 0x1

.field public static final DISPLAY_ALIGNMENT_RIGHT_OR_BOTTOM:I = 0x2

.field public static final DISPLAY_ALIGNMENT_TOP_OR_LEFT:I = 0x0

.field private static final HEX_ARRAY:[C

.field public static final LIMITER_MODE_NOMINAL:I = 0x0

.field public static final LIMITER_MODE_SLOWMO:I = 0x2

.field public static final LIMITER_MODE_TURBO:I = 0x1

.field public static final LIMITER_MODE_UNLIMITED:I = 0x3

.field private static final MAX_VIBRATION_INTENSITY:I = 0xff

.field public static final PAD_VIBRATION_CAPABILITIES_LARGE_SMALL_MOTORS:I = 0x1

.field public static final PAD_VIBRATION_CAPABILITIES_NO_VIBRATION:I = 0x0

.field public static final PAD_VIBRATION_CAPABILITIES_SINGLE_MOTOR:I = 0x2

.field private static mDataDirectory:Ljava/lang/String; = null

.field private static mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity; = null

.field private static mEmulationThread:Le3/i0; = null

.field private static mGameInfo:Le3/l0; = null

.field private static mInitialized:Z = false

.field private static mMainActivity:Lxyz/aethersx2/android/MainActivity;

.field private static mVibrationExecutor:Ljava/util/concurrent/ExecutorService;

.field private static mVibrationIntensityEffects:[Landroid/os/VibrationEffect;


# direct methods
.method public static constructor <clinit>()V
    .registers 6

    const-string v0, "0123456789ABCDEF"

    .line 1
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    sput-object v0, Lxyz/aethersx2/android/NativeLibrary;->HEX_ARRAY:[C

    const-string v0, "emucore"

    .line 2
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    const/16 v0, 0xff

    new-array v1, v0, [Landroid/os/VibrationEffect;

    .line 3
    sput-object v1, Lxyz/aethersx2/android/NativeLibrary;->mVibrationIntensityEffects:[Landroid/os/VibrationEffect;

    const/4 v1, 0x0

    :goto_14
    if-ge v1, v0, :cond_24

    .line 4
    sget-object v2, Lxyz/aethersx2/android/NativeLibrary;->mVibrationIntensityEffects:[Landroid/os/VibrationEffect;

    const-wide/16 v3, 0x3e8

    add-int/lit8 v5, v1, 0x1

    .line 5
    invoke-static {v3, v4, v5}, Landroid/os/VibrationEffect;->createOneShot(JI)Landroid/os/VibrationEffect;

    move-result-object v3

    aput-object v3, v2, v1

    move v1, v5

    goto :goto_14

    :cond_24
    return-void
.end method

.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroid/os/Vibrator;I)V
    .registers 2

    invoke-static {p0, p1}, Lxyz/aethersx2/android/NativeLibrary;->lambda$setVibratorIntensity$2(Landroid/os/Vibrator;I)V

    return-void
.end method

.method public static native addKeyedOSDMessage(Ljava/lang/String;Ljava/lang/String;F)V
.end method

.method public static native addOSDMessage(Ljava/lang/String;F)V
.end method

.method public static addPatch(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 4

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const-string p0, "// %s\n%s\n"

    .line 1
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    .line 2
    invoke-static {p0}, Lxyz/aethersx2/android/NativeLibrary;->appendPatches(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static appendPatches(Ljava/lang/String;)Z
    .registers 7

    const-string v0, "\n"

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getGameInfo()Le3/l0;

    move-result-object v1

    if-eqz v1, :cond_d

    .line 2
    invoke-virtual {v1}, Le3/l0;->a()Ljava/nio/file/Path;

    move-result-object v1

    goto :goto_e

    :cond_d
    const/4 v1, 0x0

    :goto_e
    const/4 v2, 0x0

    if-nez v1, :cond_12

    return v2

    .line 3
    :cond_12
    :try_start_12
    invoke-static {v1}, Ljava/nio/file/Files;->readAllBytes(Ljava/nio/file/Path;)[B

    move-result-object v3

    .line 4
    array-length v4, v3

    if-lez v4, :cond_5f

    .line 5
    new-instance v4, Ljava/lang/String;

    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v4, v3, v5}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_20} :catch_5f

    .line 6
    :try_start_20
    invoke-virtual {v4, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_35

    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 8
    :cond_35
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_4e

    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_5f

    .line 10
    :cond_4e
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_5d
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_5d} :catch_5e

    goto :goto_5f

    :catch_5e
    move-object p0, v4

    :catch_5f
    :cond_5f
    :goto_5f
    const/4 v0, 0x1

    .line 11
    :try_start_60
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p0, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p0

    new-array v3, v2, [Ljava/nio/file/OpenOption;

    invoke-static {v1, p0, v3}, Ljava/nio/file/Files;->write(Ljava/nio/file/Path;[B[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;
    :try_end_6b
    .catch Ljava/lang/Exception; {:try_start_60 .. :try_end_6b} :catch_6c

    return v0

    .line 12
    :catch_6c
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getContext()Landroid/content/Context;

    move-result-object p0

    const-string v1, "Failed to save new patch data."

    invoke-static {p0, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return v2
.end method

.method public static native applySettings()V
.end method

.method public static synthetic b(Landroid/os/Vibrator;)V
    .registers 1

    invoke-static {p0}, Lxyz/aethersx2/android/NativeLibrary;->lambda$setVibratorIntensity$1(Landroid/os/Vibrator;)V

    return-void
.end method

.method private static bytesToHex([B)Ljava/lang/String;
    .registers 7

    .line 1
    array-length v0, p0

    mul-int/lit8 v0, v0, 0x2

    new-array v0, v0, [C

    const/4 v1, 0x0

    .line 2
    :goto_6
    array-length v2, p0

    if-ge v1, v2, :cond_22

    .line 3
    aget-byte v2, p0, v1

    and-int/lit16 v2, v2, 0xff

    mul-int/lit8 v3, v1, 0x2

    .line 4
    sget-object v4, Lxyz/aethersx2/android/NativeLibrary;->HEX_ARRAY:[C

    ushr-int/lit8 v5, v2, 0x4

    aget-char v5, v4, v5

    aput-char v5, v0, v3

    add-int/lit8 v3, v3, 0x1

    and-int/lit8 v2, v2, 0xf

    .line 5
    aget-char v2, v4, v2

    aput-char v2, v0, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    .line 6
    :cond_22
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([C)V

    return-object p0
.end method

.method public static synthetic c(Landroid/content/DialogInterface;I)V
    .registers 2

    invoke-static {p0, p1}, Lxyz/aethersx2/android/NativeLibrary;->lambda$importBIOS$5(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static native changeDisc(Ljava/lang/String;)V
.end method

.method public static native changeSurface(Landroid/view/Surface;II)V
.end method

.method public static declared-synchronized clearMainActivity(Lxyz/aethersx2/android/MainActivity;)V
    .registers 3

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mMainActivity:Lxyz/aethersx2/android/MainActivity;

    if-ne v1, p0, :cond_a

    const/4 p0, 0x0

    .line 2
    sput-object p0, Lxyz/aethersx2/android/NativeLibrary;->mMainActivity:Lxyz/aethersx2/android/MainActivity;
    :try_end_a
    .catchall {:try_start_3 .. :try_end_a} :catchall_c

    .line 3
    :cond_a
    monitor-exit v0

    return-void

    :catchall_c
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static declared-synchronized clearState()V
    .registers 2

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    const/4 v1, 0x0

    .line 1
    :try_start_4
    sput-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationThread:Le3/i0;

    .line 2
    sput-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity;

    .line 3
    sput-object v1, Lxyz/aethersx2/android/NativeLibrary;->mGameInfo:Le3/l0;
    :try_end_a
    .catchall {:try_start_4 .. :try_end_a} :catchall_c

    .line 4
    monitor-exit v0

    return-void

    :catchall_c
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static native createMemoryCard(Ljava/lang/String;II)Z
.end method

.method public static synthetic d(IILandroid/os/Vibrator;Landroid/os/Vibrator;Ljava/lang/Object;)V
    .registers 5

    invoke-static {p0, p1, p2, p3, p4}, Lxyz/aethersx2/android/NativeLibrary;->lambda$setManagedVibratorIntensity$4(IILandroid/os/Vibrator;Landroid/os/Vibrator;Ljava/lang/Object;)V

    return-void
.end method

.method public static deletePatches()Z
    .registers 3

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getGameInfo()Le3/l0;

    move-result-object v0

    if-eqz v0, :cond_b

    .line 2
    invoke-virtual {v0}, Le3/l0;->a()Ljava/nio/file/Path;

    move-result-object v0

    goto :goto_c

    :cond_b
    const/4 v0, 0x0

    :goto_c
    const/4 v1, 0x0

    if-nez v0, :cond_10

    return v1

    .line 3
    :cond_10
    new-instance v2, Ljava/io/File;

    invoke-interface {v0}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_20

    return v1

    .line 5
    :cond_20
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    move-result v0

    return v0
.end method

.method public static synthetic e()V
    .registers 0

    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->lambda$showPauseMenu$7()V

    return-void
.end method

.method public static synthetic f(Landroid/content/DialogInterface;I)V
    .registers 2

    invoke-static {p0, p1}, Lxyz/aethersx2/android/NativeLibrary;->lambda$importBIOS$6(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic g(Ljava/lang/String;Ljava/lang/String;Le3/k;)V
    .registers 3

    invoke-static {p0, p1, p2}, Lxyz/aethersx2/android/NativeLibrary;->lambda$reportErrorAsync$0(Ljava/lang/String;Ljava/lang/String;Le3/k;)V

    return-void
.end method

.method private static declared-synchronized gameChanged(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .registers 12

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mGameInfo:Le3/l0;

    if-eqz v1, :cond_17

    .line 2
    iget-object v1, v1, Le3/l0;->a:Ljava/lang/String;

    .line 3
    invoke-static {p0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mGameInfo:Le3/l0;

    .line 4
    iget v1, v1, Le3/l0;->e:I
    :try_end_13
    .catchall {:try_start_3 .. :try_end_13} :catchall_33

    if-ne v1, p3, :cond_17

    .line 5
    monitor-exit v0

    return-void

    :cond_17
    const/4 v1, 0x0

    if-eqz p0, :cond_24

    .line 6
    :try_start_1a
    invoke-static {p0}, Lxyz/aethersx2/android/NativeLibrary;->getGameListEntry(Ljava/lang/String;)Lxyz/aethersx2/android/GameListEntry;

    move-result-object v2

    if-eqz v2, :cond_24

    .line 7
    invoke-virtual {v2}, Lxyz/aethersx2/android/GameListEntry;->getCoverPath()Ljava/lang/String;

    move-result-object v1

    :cond_24
    move-object v6, v1

    .line 8
    new-instance v7, Le3/l0;

    move-object v1, v7

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v1 .. v6}, Le3/l0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, Lxyz/aethersx2/android/NativeLibrary;->mGameInfo:Le3/l0;
    :try_end_31
    .catchall {:try_start_1a .. :try_end_31} :catchall_33

    .line 9
    monitor-exit v0

    return-void

    :catchall_33
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static native getAvailableMemoryCards(Z)[Lxyz/aethersx2/android/MemoryCardInfo;
.end method

.method public static native getBIOSDescription(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public static declared-synchronized getContext()Landroid/content/Context;
    .registers 2

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity;
    :try_end_5
    .catchall {:try_start_3 .. :try_end_5} :catchall_d

    if-eqz v1, :cond_9

    .line 2
    monitor-exit v0

    return-object v1

    .line 3
    :cond_9
    :try_start_9
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mMainActivity:Lxyz/aethersx2/android/MainActivity;
    :try_end_b
    .catchall {:try_start_9 .. :try_end_b} :catchall_d

    monitor-exit v0

    return-object v1

    :catchall_d
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static getDataDirectory()Ljava/lang/String;
    .registers 1

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    return-object v0
.end method

.method public static native getDriverInfo()Ljava/lang/String;
.end method

.method public static declared-synchronized getEmulationActivity()Lxyz/aethersx2/android/EmulationActivity;
    .registers 2

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity;
    :try_end_5
    .catchall {:try_start_3 .. :try_end_5} :catchall_7

    monitor-exit v0

    return-object v1

    :catchall_7
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static native getFullScmVersion()Ljava/lang/String;
.end method

.method public static declared-synchronized getGameInfo()Le3/l0;
    .registers 2

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mGameInfo:Le3/l0;
    :try_end_5
    .catchall {:try_start_3 .. :try_end_5} :catchall_7

    monitor-exit v0

    return-object v1

    :catchall_7
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static native getGameListEntries()[Lxyz/aethersx2/android/GameListEntry;
.end method

.method public static native getGameListEntry(Ljava/lang/String;)Lxyz/aethersx2/android/GameListEntry;
.end method

.method public static getGameSettingsPath(I)Ljava/lang/String;
    .registers 6

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "gamesettings"

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x1

    new-array v4, v2, [Ljava/lang/Object;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    aput-object p0, v4, v3

    const-string p0, "%08X.ini"

    invoke-static {p0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    aput-object p0, v1, v2

    invoke-static {v0, v1}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object p0

    invoke-interface {p0}, Ljava/nio/file/Path;->toAbsolutePath()Ljava/nio/file/Path;

    move-result-object p0

    invoke-interface {p0}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static native getHotkeyInfoList()[Lxyz/aethersx2/android/HotkeyInfo;
.end method

.method public static native getMemoryCardInfo(Ljava/lang/String;)Lxyz/aethersx2/android/MemoryCardInfo;
.end method

.method public static getMemoryCardPath(I)Ljava/lang/String;
    .registers 6

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "memcards"

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x1

    new-array v4, v2, [Ljava/lang/Object;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    aput-object p0, v4, v3

    const-string p0, "Mcd%03d.ps2"

    invoke-static {p0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    aput-object p0, v1, v2

    invoke-static {v0, v1}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object p0

    invoke-interface {p0}, Ljava/nio/file/Path;->toAbsolutePath()Ljava/nio/file/Path;

    move-result-object p0

    invoke-interface {p0}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static native getPadBindNames(Ljava/lang/String;)[Ljava/lang/String;
.end method

.method public static native getPadVibrationCapabilities(Ljava/lang/String;)I
.end method

.method public static native getPathForSerialAndCRC(Ljava/lang/String;I)Ljava/lang/String;
.end method

.method public static getPnachPath(I)Ljava/nio/file/Path;
    .registers 6

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "cheats"

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x1

    new-array v4, v2, [Ljava/lang/Object;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    aput-object p0, v4, v3

    const-string p0, "%08X.pnach"

    invoke-static {p0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    aput-object p0, v1, v2

    invoke-static {v0, v1}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object p0

    invoke-interface {p0}, Ljava/nio/file/Path;->toAbsolutePath()Ljava/nio/file/Path;

    move-result-object p0

    return-object p0
.end method

.method public static getSaveStateDirectory()Ljava/nio/file/Path;
    .registers 2

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    const-string v1, "sstates"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object v0

    return-object v0
.end method

.method public static getSaveStatePath(Ljava/lang/String;II)Ljava/nio/file/Path;
    .registers 8

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    const/4 v1, 0x2

    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "sstates"

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const/4 v3, 0x3

    new-array v3, v3, [Ljava/lang/Object;

    aput-object p0, v3, v4

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    const/4 p1, 0x1

    aput-object p0, v3, p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    aput-object p0, v3, v1

    const-string p0, "%s (%08X).%02d.p2s"

    invoke-static {p0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    aput-object p0, v2, p1

    invoke-static {v0, v2}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object p0

    invoke-interface {p0}, Ljava/nio/file/Path;->toAbsolutePath()Ljava/nio/file/Path;

    move-result-object p0

    return-object p0
.end method

.method public static native getScmVersion()Ljava/lang/String;
.end method

.method public static getSignatures(Landroid/content/Context;)[Ljava/lang/String;
    .registers 6

    const/4 v0, 0x0

    .line 1
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/16 v2, 0x40

    .line 3
    invoke-virtual {v1, p0, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    if-nez p0, :cond_14

    return-object v0

    .line 4
    :cond_14
    array-length v1, p0

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    .line 5
    :goto_18
    array-length v3, p0

    if-ge v2, v3, :cond_37

    const-string v3, "SHA"

    .line 6
    invoke-static {v3}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v3

    .line 7
    aget-object v4, p0, v2

    invoke-virtual {v4}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/security/MessageDigest;->update([B)V

    .line 8
    invoke-virtual {v3}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v3

    invoke-static {v3}, Lxyz/aethersx2/android/NativeLibrary;->bytesToHex([B)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2
    :try_end_34
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_34} :catch_38

    add-int/lit8 v2, v2, 0x1

    goto :goto_18

    :cond_37
    return-object v1

    :catch_38
    move-exception p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Exception;->printStackTrace()V

    return-object v0
.end method

.method private static getVibrationExecutor()Ljava/util/concurrent/ExecutorService;
    .registers 1

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mVibrationExecutor:Ljava/util/concurrent/ExecutorService;

    if-nez v0, :cond_a

    .line 2
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Lxyz/aethersx2/android/NativeLibrary;->mVibrationExecutor:Ljava/util/concurrent/ExecutorService;

    .line 3
    :cond_a
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mVibrationExecutor:Ljava/util/concurrent/ExecutorService;

    return-object v0
.end method

.method public static synthetic h(Landroid/os/Vibrator;Landroid/os/Vibrator;)V
    .registers 2

    invoke-static {p0, p1}, Lxyz/aethersx2/android/NativeLibrary;->lambda$setManagedVibratorIntensity$3(Landroid/os/Vibrator;Landroid/os/Vibrator;)V

    return-void
.end method

.method public static native handleControllerAxisEvent(IIF)V
.end method

.method public static native handleControllerButtonEvent(IIZ)V
.end method

.method public static native hasAnyBindingsForControllerButton(II)Z
.end method

.method public static declared-synchronized hasEmulationThread()Z
    .registers 2

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationThread:Le3/i0;
    :try_end_5
    .catchall {:try_start_3 .. :try_end_5} :catchall_c

    if-eqz v1, :cond_9

    const/4 v1, 0x1

    goto :goto_a

    :cond_9
    const/4 v1, 0x0

    :goto_a
    monitor-exit v0

    return v1

    :catchall_c
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static native hasValidRenderSurface()Z
.end method

.method public static importBIOS(Landroid/content/Context;Landroid/net/Uri;)Z
    .registers 10

    const-string v0, "OK"

    const/4 v1, 0x1

    const/4 v2, 0x0

    .line 1
    :try_start_4
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    invoke-virtual {v3, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p1
    :try_end_c
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_c} :catch_d8

    .line 2
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/high16 v4, 0x80000

    :try_start_13
    new-array v4, v4, [B

    .line 3
    :goto_15
    invoke-virtual {p1, v4}, Ljava/io/InputStream;->read([B)I

    move-result v5

    if-lez v5, :cond_2f

    .line 4
    invoke-virtual {v3, v4, v2, v5}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 5
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v5

    const/high16 v6, 0x800000

    if-gt v5, v6, :cond_27

    goto :goto_15

    .line 6
    :cond_27
    new-instance p1, Ljava/io/IOException;

    const-string v1, "BIOS image too large"

    invoke-direct {p1, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_2f
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_2f} :catch_be

    .line 7
    :cond_2f
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p1

    .line 8
    new-instance v3, Ljava/util/zip/CRC32;

    invoke-direct {v3}, Ljava/util/zip/CRC32;-><init>()V

    .line 9
    invoke-virtual {v3, p1}, Ljava/util/zip/CRC32;->update([B)V

    new-array v4, v1, [Ljava/lang/Object;

    .line 10
    invoke-virtual {v3}, Ljava/util/zip/CRC32;->getValue()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    aput-object v3, v4, v2

    const-string v3, "%08X.bin"

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    .line 11
    new-instance v4, Ljava/io/File;

    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getDataDirectory()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    new-array v6, v6, [Ljava/lang/String;

    const-string v7, "bios"

    aput-object v7, v6, v2

    aput-object v3, v6, v1

    invoke-static {v5, v6}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object v5

    invoke-interface {v5}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v5

    if-eqz v5, :cond_78

    const p1, 0x7f1000a7

    .line 13
    invoke-static {p0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return v2

    .line 14
    :cond_78
    :try_start_78
    new-instance v5, Ljava/io/FileOutputStream;

    invoke-direct {v5, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 15
    invoke-virtual {v5, p1}, Ljava/io/FileOutputStream;->write([B)V

    .line 16
    invoke-virtual {v5}, Ljava/io/FileOutputStream;->close()V
    :try_end_83
    .catch Ljava/io/IOException; {:try_start_78 .. :try_end_83} :catch_95

    new-array p1, v1, [Ljava/lang/Object;

    aput-object v3, p1, v2

    const-string v0, "%s imported"

    .line 17
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return v1

    :catch_95
    move-exception p1

    .line 18
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string p0, "Failed to write BIOS image: "

    invoke-static {p0}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    .line 19
    invoke-virtual {p1}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    sget-object p1, Le3/d;->t:Le3/d;

    .line 20
    invoke-virtual {p0, v0, p1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 21
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p0

    .line 22
    invoke-virtual {p0}, Landroid/app/AlertDialog;->show()V

    return v2

    .line 23
    :catch_be
    new-instance p1, Landroid/app/AlertDialog$Builder;

    invoke-direct {p1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const p0, 0x7f1000a5

    .line 24
    invoke-virtual {p1, p0}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    sget-object p1, Le3/d;->s:Le3/d;

    .line 25
    invoke-virtual {p0, v0, p1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 26
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroid/app/AlertDialog;->show()V

    return v2

    :catch_d8
    const-string p1, "Failed to open BIOS image"

    .line 28
    invoke-static {p0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return v2
.end method

.method public static importPatches(Landroid/net/Uri;)Z
    .registers 3

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getContext()Landroid/content/Context;

    move-result-object v0

    const/high16 v1, 0x100000

    invoke-static {v0, p0, v1}, Lxyz/aethersx2/android/FileHelper;->readStringFromUri(Landroid/content/Context;Landroid/net/Uri;I)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1c

    .line 2
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getContext()Landroid/content/Context;

    move-result-object p0

    const/4 v0, 0x1

    const-string v1, "Failed to read patch data for import."

    invoke-static {p0, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    const/4 p0, 0x0

    return p0

    .line 3
    :cond_1c
    invoke-static {p0}, Lxyz/aethersx2/android/NativeLibrary;->appendPatches(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method private static native initialize(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public static initializeOnce(Landroid/content/Context;)Z
    .registers 6

    .line 1
    sget-boolean v0, Lxyz/aethersx2/android/NativeLibrary;->mInitialized:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_6

    return v1

    :cond_6
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    if-nez v0, :cond_11

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getDataDir()Ljava/io/File;

    move-result-object v0

    .line 4
    :cond_11
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const/4 v3, 0x0

    aput-object v2, v0, v3

    sget-object v2, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    aput-object v2, v0, v1

    const-string v2, "%s %s"

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 6
    sget-object v2, Lxyz/aethersx2/android/NativeLibrary;->mDataDirectory:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v4

    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-static {p0, v2, v4, v0}, Lxyz/aethersx2/android/NativeLibrary;->initialize(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_3a

    return v3

    .line 7
    :cond_3a
    sput-boolean v1, Lxyz/aethersx2/android/NativeLibrary;->mInitialized:Z

    return v1
.end method

.method public static native isBIOSAvailable()Z
.end method

.method public static native isVMPaused()Z
.end method

.method private static synthetic lambda$importBIOS$5(Landroid/content/DialogInterface;I)V
    .registers 2

    return-void
.end method

.method private static synthetic lambda$importBIOS$6(Landroid/content/DialogInterface;I)V
    .registers 2

    return-void
.end method

.method private static synthetic lambda$reportErrorAsync$0(Ljava/lang/String;Ljava/lang/String;Le3/k;)V
    .registers 6

    const/4 v0, 0x1

    if-eqz p0, :cond_14

    if-eqz p1, :cond_14

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    aput-object p1, v1, v0

    const-string p0, "%s\n%s"

    .line 1
    invoke-static {p0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    goto :goto_18

    :cond_14
    if-eqz p1, :cond_17

    goto :goto_18

    :cond_17
    const/4 p1, 0x0

    :goto_18
    if-eqz p1, :cond_21

    .line 2
    invoke-static {p2, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    :cond_21
    return-void
.end method

.method private static synthetic lambda$setManagedVibratorIntensity$3(Landroid/os/Vibrator;Landroid/os/Vibrator;)V
    .registers 2

    if-eqz p0, :cond_5

    .line 1
    invoke-virtual {p0}, Landroid/os/Vibrator;->cancel()V

    :cond_5
    if-eqz p1, :cond_a

    .line 2
    invoke-virtual {p1}, Landroid/os/Vibrator;->cancel()V

    :cond_a
    return-void
.end method

.method private static synthetic lambda$setManagedVibratorIntensity$4(IILandroid/os/Vibrator;Landroid/os/Vibrator;Ljava/lang/Object;)V
    .registers 7

    if-nez p0, :cond_11

    if-nez p1, :cond_11

    .line 1
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getVibrationExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p0

    new-instance p1, Le3/h;

    invoke-direct {p1, p2, p3}, Le3/h;-><init>(Landroid/os/Vibrator;Landroid/os/Vibrator;)V

    invoke-interface {p0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void

    .line 2
    :cond_11
    invoke-static {}, Landroid/os/CombinedVibration;->startParallel()Landroid/os/CombinedVibration$ParallelCombination;

    move-result-object v0

    if-eqz p2, :cond_2a

    if-lez p0, :cond_27

    .line 3
    invoke-virtual {p2}, Landroid/os/Vibrator;->getId()I

    move-result p2

    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mVibrationIntensityEffects:[Landroid/os/VibrationEffect;

    add-int/lit8 p0, p0, -0x1

    aget-object p0, v1, p0

    invoke-virtual {v0, p2, p0}, Landroid/os/CombinedVibration$ParallelCombination;->addVibrator(ILandroid/os/VibrationEffect;)Landroid/os/CombinedVibration$ParallelCombination;

    goto :goto_2a

    .line 4
    :cond_27
    invoke-virtual {p2}, Landroid/os/Vibrator;->cancel()V

    :cond_2a
    :goto_2a
    if-eqz p3, :cond_3f

    if-lez p1, :cond_3c

    .line 5
    invoke-virtual {p3}, Landroid/os/Vibrator;->getId()I

    move-result p0

    sget-object p2, Lxyz/aethersx2/android/NativeLibrary;->mVibrationIntensityEffects:[Landroid/os/VibrationEffect;

    add-int/lit8 p1, p1, -0x1

    aget-object p1, p2, p1

    invoke-virtual {v0, p0, p1}, Landroid/os/CombinedVibration$ParallelCombination;->addVibrator(ILandroid/os/VibrationEffect;)Landroid/os/CombinedVibration$ParallelCombination;

    goto :goto_3f

    .line 6
    :cond_3c
    invoke-virtual {p3}, Landroid/os/Vibrator;->cancel()V

    .line 7
    :cond_3f
    :goto_3f
    check-cast p4, Landroid/os/VibratorManager;

    invoke-virtual {v0}, Landroid/os/CombinedVibration$ParallelCombination;->combine()Landroid/os/CombinedVibration;

    move-result-object p0

    invoke-virtual {p4, p0}, Landroid/os/VibratorManager;->vibrate(Landroid/os/CombinedVibration;)V

    return-void
.end method

.method private static synthetic lambda$setVibratorIntensity$1(Landroid/os/Vibrator;)V
    .registers 1

    .line 1
    invoke-virtual {p0}, Landroid/os/Vibrator;->cancel()V

    return-void
.end method

.method private static synthetic lambda$setVibratorIntensity$2(Landroid/os/Vibrator;I)V
    .registers 3

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mVibrationIntensityEffects:[Landroid/os/VibrationEffect;

    add-int/lit8 p1, p1, -0x1

    aget-object p1, v0, p1

    invoke-virtual {p0, p1}, Landroid/os/Vibrator;->vibrate(Landroid/os/VibrationEffect;)V

    return-void
.end method

.method private static synthetic lambda$showPauseMenu$7()V
    .registers 1

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity;

    invoke-virtual {v0}, Lxyz/aethersx2/android/EmulationActivity;->A()V

    return-void
.end method

.method public static native loadStateSlot(I)V
.end method

.method public static native lookupGameNameBySerial(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public static native pauseVM(Z)V
.end method

.method public static readPackageFile(Landroid/content/Context;Ljava/lang/String;)[B
    .registers 5

    const/4 v0, 0x0

    .line 1
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p0

    const/4 v1, 0x2

    invoke-virtual {p0, p1, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;I)Ljava/io/InputStream;

    move-result-object p0
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_a} :catch_2a

    .line 2
    :try_start_a
    invoke-virtual {p0}, Ljava/io/InputStream;->available()I

    move-result p1

    new-array v1, p1, [B

    .line 3
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->read([B)I

    move-result v2
    :try_end_14
    .catchall {:try_start_a .. :try_end_14} :catchall_1e

    if-eq v2, p1, :cond_1a

    .line 4
    :try_start_16
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    return-object v0

    :cond_1a
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_1d
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_1d} :catch_2a

    return-object v1

    :catchall_1e
    move-exception p1

    if-eqz p0, :cond_29

    .line 5
    :try_start_21
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_24
    .catchall {:try_start_21 .. :try_end_24} :catchall_25

    goto :goto_29

    :catchall_25
    move-exception p0

    :try_start_26
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_29
    :goto_29
    throw p1
    :try_end_2a
    .catch Ljava/io/IOException; {:try_start_26 .. :try_end_2a} :catch_2a

    :catch_2a
    return-object v0
.end method

.method public static readPackageFile(Ljava/lang/String;)[B
    .registers 2

    .line 6
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p0}, Lxyz/aethersx2/android/NativeLibrary;->readPackageFile(Landroid/content/Context;Ljava/lang/String;)[B

    move-result-object p0

    return-object p0
.end method

.method public static readPackageFileToString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p0

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;I)Ljava/io/InputStream;

    move-result-object p0
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_9} :catch_3a

    const/16 p1, 0x400

    :try_start_b
    new-array v0, p1, [C

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 3
    new-instance v2, Ljava/io/InputStreamReader;

    const-string v3, "UTF-8"

    invoke-direct {v2, p0, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    :goto_19
    const/4 v3, 0x0

    .line 4
    invoke-virtual {v2, v0, v3, p1}, Ljava/io/InputStreamReader;->read([CII)I

    move-result v4

    if-lez v4, :cond_24

    .line 5
    invoke-virtual {v1, v0, v3, v4}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    goto :goto_19

    .line 6
    :cond_24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_28
    .catchall {:try_start_b .. :try_end_28} :catchall_2e

    if-eqz p0, :cond_2d

    .line 7
    :try_start_2a
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_2d
    .catch Ljava/io/IOException; {:try_start_2a .. :try_end_2d} :catch_3a

    :cond_2d
    return-object p1

    :catchall_2e
    move-exception p1

    if-eqz p0, :cond_39

    .line 8
    :try_start_31
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_34
    .catchall {:try_start_31 .. :try_end_34} :catchall_35

    goto :goto_39

    :catchall_35
    move-exception p0

    :try_start_36
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_39
    :goto_39
    throw p1
    :try_end_3a
    .catch Ljava/io/IOException; {:try_start_36 .. :try_end_3a} :catch_3a

    :catch_3a
    const/4 p0, 0x0

    return-object p0
.end method

.method public static readPackageFileToString(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 9
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p0}, Lxyz/aethersx2/android/NativeLibrary;->readPackageFileToString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static native refreshGameList(ZLxyz/aethersx2/android/AndroidProgressCallback;)V
.end method

.method public static native reloadGameSettings()V
.end method

.method public static native reloadPatches()V
.end method

.method public static declared-synchronized reportErrorAsync(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity;

    if-eqz v1, :cond_8

    goto :goto_a

    :cond_8
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mMainActivity:Lxyz/aethersx2/android/MainActivity;
    :try_end_a
    .catchall {:try_start_3 .. :try_end_a} :catchall_18

    :goto_a
    if-nez v1, :cond_e

    .line 2
    monitor-exit v0

    return-void

    .line 3
    :cond_e
    :try_start_e
    new-instance v2, Le3/i;

    invoke-direct {v2, p0, p1, v1}, Le3/i;-><init>(Ljava/lang/String;Ljava/lang/String;Le3/k;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_16
    .catchall {:try_start_e .. :try_end_16} :catchall_18

    .line 4
    monitor-exit v0

    return-void

    :catchall_18
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static native resetVM()V
.end method

.method public static native runVMThread(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;)V
.end method

.method public static native saveStateSlot(I)V
.end method

.method public static native setDefaultSettings(Z)V
.end method

.method public static native setDefaultSettingsToIni(Ljava/lang/String;Z)V
.end method

.method public static native setDisplayAlignment(I)V
.end method

.method public static native setInputDevices([Lxyz/aethersx2/android/NativeLibrary$InputDeviceInfo;)V
.end method

.method public static declared-synchronized setMainActivity(Lxyz/aethersx2/android/MainActivity;)V
    .registers 2

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sput-object p0, Lxyz/aethersx2/android/NativeLibrary;->mMainActivity:Lxyz/aethersx2/android/MainActivity;
    :try_end_5
    .catchall {:try_start_3 .. :try_end_5} :catchall_7

    .line 2
    monitor-exit v0

    return-void

    :catchall_7
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized setManagedVibratorIntensity(Ljava/lang/Object;Landroid/os/Vibrator;ILandroid/os/Vibrator;I)V
    .registers 14

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-ge v1, v2, :cond_15

    if-eqz p1, :cond_e

    .line 2
    invoke-static {p1, p2}, Lxyz/aethersx2/android/NativeLibrary;->setVibratorIntensity(Landroid/os/Vibrator;I)V

    :cond_e
    if-eqz p3, :cond_13

    .line 3
    invoke-static {p3, p4}, Lxyz/aethersx2/android/NativeLibrary;->setVibratorIntensity(Landroid/os/Vibrator;I)V
    :try_end_13
    .catchall {:try_start_3 .. :try_end_13} :catchall_29

    .line 4
    :cond_13
    monitor-exit v0

    return-void

    .line 5
    :cond_15
    :try_start_15
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getVibrationExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    new-instance v8, Le3/a1;

    move-object v2, v8

    move v3, p2

    move v4, p4

    move-object v5, p1

    move-object v6, p3

    move-object v7, p0

    invoke-direct/range {v2 .. v7}, Le3/a1;-><init>(IILandroid/os/Vibrator;Landroid/os/Vibrator;Ljava/lang/Object;)V

    invoke-interface {v1, v8}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_27
    .catchall {:try_start_15 .. :try_end_27} :catchall_29

    .line 6
    monitor-exit v0

    return-void

    :catchall_29
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static native setPadValue(IIF)V
.end method

.method public static declared-synchronized setVibratorIntensity(Landroid/os/Vibrator;I)V
    .registers 5

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    if-lez p1, :cond_17

    const/16 v1, 0xff

    if-le p1, v1, :cond_a

    goto :goto_17

    .line 1
    :cond_a
    :try_start_a
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getVibrationExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    new-instance v2, Le3/g;

    invoke-direct {v2, p0, p1}, Le3/g;-><init>(Landroid/os/Vibrator;I)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    goto :goto_23

    .line 2
    :cond_17
    :goto_17
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->getVibrationExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    new-instance v1, Le3/k0;

    invoke-direct {v1, p0}, Le3/k0;-><init>(Landroid/os/Vibrator;)V

    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_23
    .catchall {:try_start_a .. :try_end_23} :catchall_25

    .line 3
    :goto_23
    monitor-exit v0

    return-void

    :catchall_25
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static declared-synchronized showPauseMenu()V
    .registers 3

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sget-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity;

    if-eqz v1, :cond_c

    .line 2
    sget-object v2, Le3/b1;->d:Le3/b1;

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_c
    .catchall {:try_start_3 .. :try_end_c} :catchall_e

    .line 3
    :cond_c
    monitor-exit v0

    return-void

    :catchall_e
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static declared-synchronized startEmulationThread(Lxyz/aethersx2/android/EmulationActivity;Ljava/lang/String;ZLjava/lang/String;)V
    .registers 7

    const-class v0, Lxyz/aethersx2/android/NativeLibrary;

    monitor-enter v0

    .line 1
    :try_start_3
    sput-object p0, Lxyz/aethersx2/android/NativeLibrary;->mEmulationActivity:Lxyz/aethersx2/android/EmulationActivity;

    .line 2
    sget v1, Le3/i0;->i:I

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const-string v2, "Starting emulation thread (%s)..."

    .line 3
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "EmulationThread"

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    new-instance v1, Le3/i0;

    invoke-direct {v1, p0, p1, p2, p3}, Le3/i0;-><init>(Lxyz/aethersx2/android/EmulationActivity;Ljava/lang/String;ZLjava/lang/String;)V

    .line 5
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 6
    sput-object v1, Lxyz/aethersx2/android/NativeLibrary;->mEmulationThread:Le3/i0;
    :try_end_22
    .catchall {:try_start_3 .. :try_end_22} :catchall_24

    .line 7
    monitor-exit v0

    return-void

    :catchall_24
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static stopEmulationThread()V
    .registers 3

    .line 1
    sget-object v0, Lxyz/aethersx2/android/NativeLibrary;->mEmulationThread:Le3/i0;

    if-nez v0, :cond_5

    return-void

    .line 2
    :cond_5
    monitor-enter v0

    const/4 v1, 0x0

    .line 3
    :try_start_7
    iput-boolean v1, v0, Le3/i0;->g:Z

    .line 4
    monitor-exit v0
    :try_end_a
    .catchall {:try_start_7 .. :try_end_a} :catchall_2c

    .line 5
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->stopVMThreadLoop()V

    .line 6
    :try_start_d
    invoke-virtual {v0}, Ljava/lang/Thread;->join()V
    :try_end_10
    .catch Ljava/lang/InterruptedException; {:try_start_d .. :try_end_10} :catch_11

    goto :goto_28

    :catch_11
    move-exception v0

    const-string v1, "EmulationThread"

    const-string v2, "join() interrupted: "

    .line 7
    invoke-static {v2}, Landroid/support/v4/media/b;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/InterruptedException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    :goto_28
    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->clearState()V

    return-void

    :catchall_2c
    move-exception v1

    .line 9
    :try_start_2d
    monitor-exit v0
    :try_end_2e
    .catchall {:try_start_2d .. :try_end_2e} :catchall_2c

    throw v1
.end method

.method public static native stopVMThreadLoop()V
.end method

.method public static native toggleLimiterMode(I)V
.end method

.method public static native toggleSoftwareRenderer()V
.end method

###### Class xyz.aethersx2.android.NativeLibrary.InputDeviceInfo (xyz.aethersx2.android.NativeLibrary$InputDeviceInfo)
.class public Lxyz/aethersx2/android/NativeLibrary$InputDeviceInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/NativeLibrary;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InputDeviceInfo"
.end annotation


# instance fields
.field public descriptor:Ljava/lang/String;

.field public vibratorManager:Ljava/lang/Object;

.field public vibrators:[Landroid/os/Vibrator;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class e3.a1 (e3.a1)
.class public final synthetic Le3/a1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Landroid/os/Vibrator;

.field public final synthetic g:Landroid/os/Vibrator;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILandroid/os/Vibrator;Landroid/os/Vibrator;Ljava/lang/Object;)V
    .registers 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Le3/a1;->d:I

    iput p2, p0, Le3/a1;->e:I

    iput-object p3, p0, Le3/a1;->f:Landroid/os/Vibrator;

    iput-object p4, p0, Le3/a1;->g:Landroid/os/Vibrator;

    iput-object p5, p0, Le3/a1;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 6

    iget v0, p0, Le3/a1;->d:I

    iget v1, p0, Le3/a1;->e:I

    iget-object v2, p0, Le3/a1;->f:Landroid/os/Vibrator;

    iget-object v3, p0, Le3/a1;->g:Landroid/os/Vibrator;

    iget-object v4, p0, Le3/a1;->h:Ljava/lang/Object;

    invoke-static {v0, v1, v2, v3, v4}, Lxyz/aethersx2/android/NativeLibrary;->d(IILandroid/os/Vibrator;Landroid/os/Vibrator;Ljava/lang/Object;)V

    return-void
.end method

###### Class e3.b1 (e3.b1)
.class public final synthetic Le3/b1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final synthetic d:Le3/b1;


# direct methods
.method public static synthetic constructor <clinit>()V
    .registers 1

    new-instance v0, Le3/b1;

    invoke-direct {v0}, Le3/b1;-><init>()V

    sput-object v0, Le3/b1;->d:Le3/b1;

    return-void
.end method

.method public synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 1

    invoke-static {}, Lxyz/aethersx2/android/NativeLibrary;->e()V

    return-void
.end method
