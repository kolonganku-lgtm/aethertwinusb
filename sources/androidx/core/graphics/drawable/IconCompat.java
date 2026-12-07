package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1139k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1141b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1149j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1140a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1142c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f1143d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1144e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1145f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1146g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1147h = f1139k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1148i = null;

    public String toString() {
        String str;
        int iIntValue;
        if (this.f1140a == -1) {
            return String.valueOf(this.f1141b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1140a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1140a) {
            case 1:
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1141b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1141b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1149j);
                sb.append(" id=");
                Object[] objArr = new Object[1];
                int i3 = this.f1140a;
                if (i3 == -1) {
                    int i4 = Build.VERSION.SDK_INT;
                    Icon icon = (Icon) this.f1141b;
                    if (i4 >= 28) {
                        iIntValue = icon.getResId();
                    } else {
                        try {
                            iIntValue = ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
                        } catch (IllegalAccessException e4) {
                            Log.e("IconCompat", "Unable to get icon resource", e4);
                            iIntValue = 0;
                        } catch (NoSuchMethodException e5) {
                            Log.e("IconCompat", "Unable to get icon resource", e5);
                            iIntValue = 0;
                        } catch (InvocationTargetException e6) {
                            Log.e("IconCompat", "Unable to get icon resource", e6);
                            iIntValue = 0;
                        }
                    }
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f1144e;
                }
                objArr[0] = Integer.valueOf(iIntValue);
                sb.append(String.format("0x%08x", objArr));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1144e);
                if (this.f1145f != 0) {
                    sb.append(" off=");
                    sb.append(this.f1145f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1141b);
                break;
        }
        if (this.f1146g != null) {
            sb.append(" tint=");
            sb.append(this.f1146g);
        }
        if (this.f1147h != f1139k) {
            sb.append(" mode=");
            sb.append(this.f1147h);
        }
        sb.append(")");
        return sb.toString();
    }
}
