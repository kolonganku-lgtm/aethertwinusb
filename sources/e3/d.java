package e3;

import android.content.DialogInterface;
import xyz.aethersx2.android.FileEditorActivity;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.android.MemoryCardInfo;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.android.SettingsActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ d f3567e = new d(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d f3568f = new d(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d f3569g = new d(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d f3570h = new d(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d f3571i = new d(4);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ d f3572j = new d(5);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ d f3573k = new d(6);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ d f3574l = new d(7);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d f3575m = new d(8);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ d f3576n = new d(9);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ d f3577o = new d(10);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ d f3578p = new d(11);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ d f3579q = new d(12);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ d f3580r = new d(13);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ d f3581s = new d(14);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ d f3582t = new d(15);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ d f3583u = new d(16);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ d f3584v = new d(17);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ d f3585w = new d(18);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ d f3586x = new d(19);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ d f3587y = new d(20);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ d f3588z = new d(21);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3589d;

    public /* synthetic */ d(int i3) {
        this.f3589d = i3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f3589d) {
            case 0:
                dialogInterface.dismiss();
                break;
            case 1:
                dialogInterface.dismiss();
                break;
            case 2:
                dialogInterface.dismiss();
                break;
            case 3:
                int i4 = p.f3666k;
                dialogInterface.dismiss();
                break;
            case 4:
                dialogInterface.dismiss();
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                int i5 = xyz.aethersx2.android.b.a.f5130k0;
                dialogInterface.dismiss();
                break;
            case 6:
                int i6 = FileEditorActivity.f5003v;
                dialogInterface.dismiss();
                break;
            case 7:
                int i7 = xyz.aethersx2.android.f.a.f5169g0;
                dialogInterface.dismiss();
                break;
            case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                int i8 = MainActivity.E;
                break;
            case 9:
                int i9 = MainActivity.E;
                break;
            case 10:
                int i10 = MainActivity.E;
                dialogInterface.dismiss();
                break;
            case 11:
                int i11 = MainActivity.E;
                break;
            case 12:
                int i12 = MainActivity.E;
                break;
            case 13:
                int i13 = MainActivity.E;
                break;
            case 14:
                NativeLibrary.lambda$importBIOS$5(dialogInterface, i3);
                break;
            case 15:
                NativeLibrary.lambda$importBIOS$6(dialogInterface, i3);
                break;
            case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                dialogInterface.dismiss();
                break;
            case 17:
                int i14 = SettingsActivity.f5066t;
                break;
            case 18:
                int i15 = xyz.aethersx2.android.j.f5201w;
                dialogInterface.dismiss();
                break;
            case 19:
                int i16 = xyz.aethersx2.android.j.f5201w;
                dialogInterface.dismiss();
                break;
            case 20:
                dialogInterface.dismiss();
                break;
            default:
                dialogInterface.dismiss();
                break;
        }
    }
}
