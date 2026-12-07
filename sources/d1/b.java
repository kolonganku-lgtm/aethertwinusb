package d1;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f3311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f3312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3318k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new o.a(), new o.a(), new o.a());
    }

    @Override // d1.a
    public void a() {
        int i3 = this.f3316i;
        if (i3 >= 0) {
            int i4 = this.f3311d.get(i3);
            int iDataPosition = this.f3312e.dataPosition();
            this.f3312e.setDataPosition(i4);
            this.f3312e.writeInt(iDataPosition - i4);
            this.f3312e.setDataPosition(iDataPosition);
        }
    }

    @Override // d1.a
    public a b() {
        Parcel parcel = this.f3312e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f3317j;
        if (i3 == this.f3313f) {
            i3 = this.f3314g;
        }
        return new b(parcel, iDataPosition, i3, androidx.activity.b.a(new StringBuilder(), this.f3315h, "  "), this.f3308a, this.f3309b, this.f3310c);
    }

    @Override // d1.a
    public boolean f() {
        return this.f3312e.readInt() != 0;
    }

    @Override // d1.a
    public byte[] g() {
        int i3 = this.f3312e.readInt();
        if (i3 < 0) {
            return null;
        }
        byte[] bArr = new byte[i3];
        this.f3312e.readByteArray(bArr);
        return bArr;
    }

    @Override // d1.a
    public CharSequence h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f3312e);
    }

    @Override // d1.a
    public boolean i(int i3) {
        while (this.f3317j < this.f3314g) {
            int i4 = this.f3318k;
            if (i4 == i3) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            this.f3312e.setDataPosition(this.f3317j);
            int i5 = this.f3312e.readInt();
            this.f3318k = this.f3312e.readInt();
            this.f3317j += i5;
        }
        return this.f3318k == i3;
    }

    @Override // d1.a
    public int j() {
        return this.f3312e.readInt();
    }

    @Override // d1.a
    public <T extends Parcelable> T l() {
        return (T) this.f3312e.readParcelable(b.class.getClassLoader());
    }

    @Override // d1.a
    public String n() {
        return this.f3312e.readString();
    }

    @Override // d1.a
    public void p(int i3) {
        a();
        this.f3316i = i3;
        this.f3311d.put(i3, this.f3312e.dataPosition());
        this.f3312e.writeInt(0);
        this.f3312e.writeInt(i3);
    }

    @Override // d1.a
    public void q(boolean z3) {
        this.f3312e.writeInt(z3 ? 1 : 0);
    }

    @Override // d1.a
    public void r(byte[] bArr) {
        if (bArr == null) {
            this.f3312e.writeInt(-1);
        } else {
            this.f3312e.writeInt(bArr.length);
            this.f3312e.writeByteArray(bArr);
        }
    }

    @Override // d1.a
    public void s(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f3312e, 0);
    }

    @Override // d1.a
    public void t(int i3) {
        this.f3312e.writeInt(i3);
    }

    @Override // d1.a
    public void u(Parcelable parcelable) {
        this.f3312e.writeParcelable(parcelable, 0);
    }

    @Override // d1.a
    public void v(String str) {
        this.f3312e.writeString(str);
    }

    public b(Parcel parcel, int i3, int i4, String str, o.a<String, Method> aVar, o.a<String, Method> aVar2, o.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f3311d = new SparseIntArray();
        this.f3316i = -1;
        this.f3317j = 0;
        this.f3318k = -1;
        this.f3312e = parcel;
        this.f3313f = i3;
        this.f3314g = i4;
        this.f3317j = i3;
        this.f3315h = str;
    }
}
