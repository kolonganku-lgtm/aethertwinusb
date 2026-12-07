package v0;

import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import androidx.lifecycle.s;
import i.f;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;
import o.i;

/* JADX INFO: loaded from: classes.dex */
public class b extends v0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0081b f4908b;

    public static class a<D> extends k<D> {
        @Override // androidx.lifecycle.LiveData
        public void e() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public void f() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void g(l<? super D> lVar) {
            super.g(lVar);
        }

        @Override // androidx.lifecycle.k
        public void h(D d4) {
            super.h(d4);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            d.a.a(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: v0.b$b, reason: collision with other inner class name */
    public static class C0081b extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p f4909c = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i<a> f4910b = new i<>();

        /* JADX INFO: renamed from: v0.b$b$a */
        public static class a implements p {
            @Override // androidx.lifecycle.p
            public <T extends o> T a(Class<T> cls) {
                return new C0081b();
            }
        }

        @Override // androidx.lifecycle.o
        public void a() {
            if (this.f4910b.h() > 0) {
                Objects.requireNonNull(this.f4910b.i(0));
                throw null;
            }
            i<a> iVar = this.f4910b;
            int i3 = iVar.f4456g;
            Object[] objArr = iVar.f4455f;
            for (int i4 = 0; i4 < i3; i4++) {
                objArr[i4] = null;
            }
            iVar.f4456g = 0;
            iVar.f4453d = false;
        }
    }

    public b(g gVar, s sVar) {
        this.f4907a = gVar;
        Object obj = C0081b.f4909c;
        String canonicalName = C0081b.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strA = f.a("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        o oVarB = sVar.f1624a.get(strA);
        if (!C0081b.class.isInstance(oVarB)) {
            oVarB = obj instanceof q ? ((q) obj).b(strA, C0081b.class) : ((C0081b.a) obj).a(C0081b.class);
            o oVarPut = sVar.f1624a.put(strA, oVarB);
            if (oVarPut != null) {
                oVarPut.a();
            }
        } else if (obj instanceof r) {
        }
        this.f4908b = (C0081b) oVarB;
    }

    @Override // v0.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0081b c0081b = this.f4908b;
        if (c0081b.f4910b.h() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (c0081b.f4910b.h() <= 0) {
                return;
            }
            a aVarI = c0081b.f4910b.i(0);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c0081b.f4910b.f(0));
            printWriter.print(": ");
            printWriter.println(aVarI.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        d.a.a(this.f4907a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
