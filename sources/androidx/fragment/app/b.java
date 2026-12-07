package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f1226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<String> f1227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f1228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f1229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f1234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1235m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CharSequence f1236n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList<String> f1237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<String> f1238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1239q;

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i3) {
            return new b[i3];
        }
    }

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f1353a.size();
        this.f1226d = new int[size * 5];
        if (!aVar.f1359g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1227e = new ArrayList<>(size);
        this.f1228f = new int[size];
        this.f1229g = new int[size];
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            j0.a aVar2 = aVar.f1353a.get(i3);
            int i5 = i4 + 1;
            this.f1226d[i4] = aVar2.f1369a;
            ArrayList<String> arrayList = this.f1227e;
            n nVar = aVar2.f1370b;
            arrayList.add(nVar != null ? nVar.f1408h : null);
            int[] iArr = this.f1226d;
            int i6 = i5 + 1;
            iArr[i5] = aVar2.f1371c;
            int i7 = i6 + 1;
            iArr[i6] = aVar2.f1372d;
            int i8 = i7 + 1;
            iArr[i7] = aVar2.f1373e;
            iArr[i8] = aVar2.f1374f;
            this.f1228f[i3] = aVar2.f1375g.ordinal();
            this.f1229g[i3] = aVar2.f1376h.ordinal();
            i3++;
            i4 = i8 + 1;
        }
        this.f1230h = aVar.f1358f;
        this.f1231i = aVar.f1361i;
        this.f1232j = aVar.f1221s;
        this.f1233k = aVar.f1362j;
        this.f1234l = aVar.f1363k;
        this.f1235m = aVar.f1364l;
        this.f1236n = aVar.f1365m;
        this.f1237o = aVar.f1366n;
        this.f1238p = aVar.f1367o;
        this.f1239q = aVar.f1368p;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeIntArray(this.f1226d);
        parcel.writeStringList(this.f1227e);
        parcel.writeIntArray(this.f1228f);
        parcel.writeIntArray(this.f1229g);
        parcel.writeInt(this.f1230h);
        parcel.writeString(this.f1231i);
        parcel.writeInt(this.f1232j);
        parcel.writeInt(this.f1233k);
        TextUtils.writeToParcel(this.f1234l, parcel, 0);
        parcel.writeInt(this.f1235m);
        TextUtils.writeToParcel(this.f1236n, parcel, 0);
        parcel.writeStringList(this.f1237o);
        parcel.writeStringList(this.f1238p);
        parcel.writeInt(this.f1239q ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f1226d = parcel.createIntArray();
        this.f1227e = parcel.createStringArrayList();
        this.f1228f = parcel.createIntArray();
        this.f1229g = parcel.createIntArray();
        this.f1230h = parcel.readInt();
        this.f1231i = parcel.readString();
        this.f1232j = parcel.readInt();
        this.f1233k = parcel.readInt();
        this.f1234l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1235m = parcel.readInt();
        this.f1236n = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1237o = parcel.createStringArrayList();
        this.f1238p = parcel.createStringArrayList();
        this.f1239q = parcel.readInt() != 0;
    }
}
