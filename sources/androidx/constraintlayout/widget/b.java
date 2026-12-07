package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import xyz.aethersx2.android.FileHelper;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f973d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static SparseIntArray f974e = new SparseIntArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static SparseIntArray f975f = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<String, u.a> f976a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f977b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap<Integer, a> f978c = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f980b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f981c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0012b f982d = new C0012b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f983e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, u.a> f984f = new HashMap<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C0011a f985g;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$a$a, reason: collision with other inner class name */
        public static class C0011a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int[] f986a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int[] f987b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f988c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int[] f989d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float[] f990e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f991f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int[] f992g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public String[] f993h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f994i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int[] f995j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean[] f996k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f997l = 0;

            public void a(int i3, float f4) {
                int i4 = this.f991f;
                int[] iArr = this.f989d;
                if (i4 >= iArr.length) {
                    this.f989d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f990e;
                    this.f990e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f989d;
                int i5 = this.f991f;
                iArr2[i5] = i3;
                float[] fArr2 = this.f990e;
                this.f991f = i5 + 1;
                fArr2[i5] = f4;
            }

            public void b(int i3, int i4) {
                int i5 = this.f988c;
                int[] iArr = this.f986a;
                if (i5 >= iArr.length) {
                    this.f986a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f987b;
                    this.f987b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f986a;
                int i6 = this.f988c;
                iArr3[i6] = i3;
                int[] iArr4 = this.f987b;
                this.f988c = i6 + 1;
                iArr4[i6] = i4;
            }

            public void c(int i3, String str) {
                int i4 = this.f994i;
                int[] iArr = this.f992g;
                if (i4 >= iArr.length) {
                    this.f992g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f993h;
                    this.f993h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f992g;
                int i5 = this.f994i;
                iArr2[i5] = i3;
                String[] strArr2 = this.f993h;
                this.f994i = i5 + 1;
                strArr2[i5] = str;
            }

            public void d(int i3, boolean z3) {
                int i4 = this.f997l;
                int[] iArr = this.f995j;
                if (i4 >= iArr.length) {
                    this.f995j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f996k;
                    this.f996k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f995j;
                int i5 = this.f997l;
                iArr2[i5] = i3;
                boolean[] zArr2 = this.f996k;
                this.f997l = i5 + 1;
                zArr2[i5] = z3;
            }
        }

        public void a(ConstraintLayout.a aVar) {
            C0012b c0012b = this.f982d;
            aVar.f920d = c0012b.f1013h;
            aVar.f922e = c0012b.f1015i;
            aVar.f924f = c0012b.f1017j;
            aVar.f926g = c0012b.f1019k;
            aVar.f928h = c0012b.f1021l;
            aVar.f930i = c0012b.f1023m;
            aVar.f932j = c0012b.f1025n;
            aVar.f934k = c0012b.f1027o;
            aVar.f936l = c0012b.f1029p;
            aVar.f938m = c0012b.f1030q;
            aVar.f940n = c0012b.f1031r;
            aVar.f947r = c0012b.f1032s;
            aVar.f948s = c0012b.f1033t;
            aVar.f949t = c0012b.f1034u;
            aVar.f950u = c0012b.f1035v;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = c0012b.F;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = c0012b.G;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = c0012b.H;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = c0012b.I;
            aVar.f955z = c0012b.R;
            aVar.A = c0012b.Q;
            aVar.f952w = c0012b.N;
            aVar.f954y = c0012b.P;
            aVar.D = c0012b.f1036w;
            aVar.E = c0012b.f1037x;
            aVar.f942o = c0012b.f1039z;
            aVar.f944p = c0012b.A;
            aVar.f946q = c0012b.B;
            aVar.F = c0012b.f1038y;
            aVar.S = c0012b.C;
            aVar.T = c0012b.D;
            aVar.H = c0012b.T;
            aVar.G = c0012b.U;
            aVar.J = c0012b.W;
            aVar.I = c0012b.V;
            aVar.V = c0012b.f1022l0;
            aVar.W = c0012b.f1024m0;
            aVar.K = c0012b.X;
            aVar.L = c0012b.Y;
            aVar.O = c0012b.Z;
            aVar.P = c0012b.f1000a0;
            aVar.M = c0012b.f1002b0;
            aVar.N = c0012b.f1004c0;
            aVar.Q = c0012b.f1006d0;
            aVar.R = c0012b.f1008e0;
            aVar.U = c0012b.E;
            aVar.f918c = c0012b.f1011g;
            aVar.f914a = c0012b.f1007e;
            aVar.f916b = c0012b.f1009f;
            ((ViewGroup.MarginLayoutParams) aVar).width = c0012b.f1003c;
            ((ViewGroup.MarginLayoutParams) aVar).height = c0012b.f1005d;
            String str = c0012b.f1020k0;
            if (str != null) {
                aVar.X = str;
            }
            aVar.Y = c0012b.f1028o0;
            aVar.setMarginStart(c0012b.K);
            aVar.setMarginEnd(this.f982d.J);
            aVar.a();
        }

        public final void b(int i3, ConstraintLayout.a aVar) {
            this.f979a = i3;
            C0012b c0012b = this.f982d;
            c0012b.f1013h = aVar.f920d;
            c0012b.f1015i = aVar.f922e;
            c0012b.f1017j = aVar.f924f;
            c0012b.f1019k = aVar.f926g;
            c0012b.f1021l = aVar.f928h;
            c0012b.f1023m = aVar.f930i;
            c0012b.f1025n = aVar.f932j;
            c0012b.f1027o = aVar.f934k;
            c0012b.f1029p = aVar.f936l;
            c0012b.f1030q = aVar.f938m;
            c0012b.f1031r = aVar.f940n;
            c0012b.f1032s = aVar.f947r;
            c0012b.f1033t = aVar.f948s;
            c0012b.f1034u = aVar.f949t;
            c0012b.f1035v = aVar.f950u;
            c0012b.f1036w = aVar.D;
            c0012b.f1037x = aVar.E;
            c0012b.f1038y = aVar.F;
            c0012b.f1039z = aVar.f942o;
            c0012b.A = aVar.f944p;
            c0012b.B = aVar.f946q;
            c0012b.C = aVar.S;
            c0012b.D = aVar.T;
            c0012b.E = aVar.U;
            c0012b.f1011g = aVar.f918c;
            c0012b.f1007e = aVar.f914a;
            c0012b.f1009f = aVar.f916b;
            c0012b.f1003c = ((ViewGroup.MarginLayoutParams) aVar).width;
            c0012b.f1005d = ((ViewGroup.MarginLayoutParams) aVar).height;
            c0012b.F = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            c0012b.G = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            c0012b.H = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            c0012b.I = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            c0012b.L = aVar.C;
            c0012b.T = aVar.H;
            c0012b.U = aVar.G;
            c0012b.W = aVar.J;
            c0012b.V = aVar.I;
            c0012b.f1022l0 = aVar.V;
            c0012b.f1024m0 = aVar.W;
            c0012b.X = aVar.K;
            c0012b.Y = aVar.L;
            c0012b.Z = aVar.O;
            c0012b.f1000a0 = aVar.P;
            c0012b.f1002b0 = aVar.M;
            c0012b.f1004c0 = aVar.N;
            c0012b.f1006d0 = aVar.Q;
            c0012b.f1008e0 = aVar.R;
            c0012b.f1020k0 = aVar.X;
            c0012b.N = aVar.f952w;
            c0012b.P = aVar.f954y;
            c0012b.M = aVar.f951v;
            c0012b.O = aVar.f953x;
            c0012b.R = aVar.f955z;
            c0012b.Q = aVar.A;
            c0012b.S = aVar.B;
            c0012b.f1028o0 = aVar.Y;
            c0012b.J = aVar.getMarginEnd();
            this.f982d.K = aVar.getMarginStart();
        }

        public final void c(int i3, androidx.constraintlayout.widget.c.a aVar) {
            b(i3, aVar);
            this.f980b.f1058d = aVar.f1076q0;
            e eVar = this.f983e;
            eVar.f1062b = aVar.f1079t0;
            eVar.f1063c = aVar.f1080u0;
            eVar.f1064d = aVar.f1081v0;
            eVar.f1065e = aVar.f1082w0;
            eVar.f1066f = aVar.f1083x0;
            eVar.f1067g = aVar.f1084y0;
            eVar.f1068h = aVar.f1085z0;
            eVar.f1070j = aVar.A0;
            eVar.f1071k = aVar.B0;
            eVar.f1072l = aVar.C0;
            eVar.f1074n = aVar.f1078s0;
            eVar.f1073m = aVar.f1077r0;
        }

        public Object clone() {
            a aVar = new a();
            C0012b c0012b = aVar.f982d;
            C0012b c0012b2 = this.f982d;
            Objects.requireNonNull(c0012b);
            c0012b.f999a = c0012b2.f999a;
            c0012b.f1003c = c0012b2.f1003c;
            c0012b.f1001b = c0012b2.f1001b;
            c0012b.f1005d = c0012b2.f1005d;
            c0012b.f1007e = c0012b2.f1007e;
            c0012b.f1009f = c0012b2.f1009f;
            c0012b.f1011g = c0012b2.f1011g;
            c0012b.f1013h = c0012b2.f1013h;
            c0012b.f1015i = c0012b2.f1015i;
            c0012b.f1017j = c0012b2.f1017j;
            c0012b.f1019k = c0012b2.f1019k;
            c0012b.f1021l = c0012b2.f1021l;
            c0012b.f1023m = c0012b2.f1023m;
            c0012b.f1025n = c0012b2.f1025n;
            c0012b.f1027o = c0012b2.f1027o;
            c0012b.f1029p = c0012b2.f1029p;
            c0012b.f1030q = c0012b2.f1030q;
            c0012b.f1031r = c0012b2.f1031r;
            c0012b.f1032s = c0012b2.f1032s;
            c0012b.f1033t = c0012b2.f1033t;
            c0012b.f1034u = c0012b2.f1034u;
            c0012b.f1035v = c0012b2.f1035v;
            c0012b.f1036w = c0012b2.f1036w;
            c0012b.f1037x = c0012b2.f1037x;
            c0012b.f1038y = c0012b2.f1038y;
            c0012b.f1039z = c0012b2.f1039z;
            c0012b.A = c0012b2.A;
            c0012b.B = c0012b2.B;
            c0012b.C = c0012b2.C;
            c0012b.D = c0012b2.D;
            c0012b.E = c0012b2.E;
            c0012b.F = c0012b2.F;
            c0012b.G = c0012b2.G;
            c0012b.H = c0012b2.H;
            c0012b.I = c0012b2.I;
            c0012b.J = c0012b2.J;
            c0012b.K = c0012b2.K;
            c0012b.L = c0012b2.L;
            c0012b.M = c0012b2.M;
            c0012b.N = c0012b2.N;
            c0012b.O = c0012b2.O;
            c0012b.P = c0012b2.P;
            c0012b.Q = c0012b2.Q;
            c0012b.R = c0012b2.R;
            c0012b.S = c0012b2.S;
            c0012b.T = c0012b2.T;
            c0012b.U = c0012b2.U;
            c0012b.V = c0012b2.V;
            c0012b.W = c0012b2.W;
            c0012b.X = c0012b2.X;
            c0012b.Y = c0012b2.Y;
            c0012b.Z = c0012b2.Z;
            c0012b.f1000a0 = c0012b2.f1000a0;
            c0012b.f1002b0 = c0012b2.f1002b0;
            c0012b.f1004c0 = c0012b2.f1004c0;
            c0012b.f1006d0 = c0012b2.f1006d0;
            c0012b.f1008e0 = c0012b2.f1008e0;
            c0012b.f1010f0 = c0012b2.f1010f0;
            c0012b.f1012g0 = c0012b2.f1012g0;
            c0012b.f1014h0 = c0012b2.f1014h0;
            c0012b.f1020k0 = c0012b2.f1020k0;
            int[] iArr = c0012b2.f1016i0;
            if (iArr == null || c0012b2.f1018j0 != null) {
                c0012b.f1016i0 = null;
            } else {
                c0012b.f1016i0 = Arrays.copyOf(iArr, iArr.length);
            }
            c0012b.f1018j0 = c0012b2.f1018j0;
            c0012b.f1022l0 = c0012b2.f1022l0;
            c0012b.f1024m0 = c0012b2.f1024m0;
            c0012b.f1026n0 = c0012b2.f1026n0;
            c0012b.f1028o0 = c0012b2.f1028o0;
            c cVar = aVar.f981c;
            c cVar2 = this.f981c;
            Objects.requireNonNull(cVar);
            cVar.f1041a = cVar2.f1041a;
            cVar.f1042b = cVar2.f1042b;
            cVar.f1044d = cVar2.f1044d;
            cVar.f1045e = cVar2.f1045e;
            cVar.f1046f = cVar2.f1046f;
            cVar.f1049i = cVar2.f1049i;
            cVar.f1047g = cVar2.f1047g;
            cVar.f1048h = cVar2.f1048h;
            d dVar = aVar.f980b;
            d dVar2 = this.f980b;
            Objects.requireNonNull(dVar);
            dVar.f1055a = dVar2.f1055a;
            dVar.f1056b = dVar2.f1056b;
            dVar.f1058d = dVar2.f1058d;
            dVar.f1059e = dVar2.f1059e;
            dVar.f1057c = dVar2.f1057c;
            e eVar = aVar.f983e;
            e eVar2 = this.f983e;
            Objects.requireNonNull(eVar);
            eVar.f1061a = eVar2.f1061a;
            eVar.f1062b = eVar2.f1062b;
            eVar.f1063c = eVar2.f1063c;
            eVar.f1064d = eVar2.f1064d;
            eVar.f1065e = eVar2.f1065e;
            eVar.f1066f = eVar2.f1066f;
            eVar.f1067g = eVar2.f1067g;
            eVar.f1068h = eVar2.f1068h;
            eVar.f1069i = eVar2.f1069i;
            eVar.f1070j = eVar2.f1070j;
            eVar.f1071k = eVar2.f1071k;
            eVar.f1072l = eVar2.f1072l;
            eVar.f1073m = eVar2.f1073m;
            eVar.f1074n = eVar2.f1074n;
            aVar.f979a = this.f979a;
            aVar.f985g = this.f985g;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0012b {

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public static SparseIntArray f998p0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1005d;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int[] f1016i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public String f1018j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public String f1020k0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f999a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1001b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1007e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1009f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1011g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1013h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1015i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1017j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1019k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1021l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1023m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1025n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f1027o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1029p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1030q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f1031r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f1032s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f1033t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f1034u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f1035v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public float f1036w = 0.5f;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f1037x = 0.5f;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f1038y = null;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f1039z = -1;
        public int A = 0;
        public float B = 0.0f;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = 0;
        public int G = 0;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = Integer.MIN_VALUE;
        public int N = Integer.MIN_VALUE;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public float T = -1.0f;
        public float U = -1.0f;
        public int V = 0;
        public int W = 0;
        public int X = 0;
        public int Y = 0;
        public int Z = -1;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f1000a0 = -1;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f1002b0 = -1;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f1004c0 = -1;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public float f1006d0 = 1.0f;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public float f1008e0 = 1.0f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f1010f0 = -1;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f1012g0 = 0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f1014h0 = -1;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public boolean f1022l0 = false;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public boolean f1024m0 = false;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f1026n0 = true;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public int f1028o0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f998p0 = sparseIntArray;
            sparseIntArray.append(42, 24);
            f998p0.append(43, 25);
            f998p0.append(45, 28);
            f998p0.append(46, 29);
            f998p0.append(51, 35);
            f998p0.append(50, 34);
            f998p0.append(23, 4);
            f998p0.append(22, 3);
            f998p0.append(18, 1);
            f998p0.append(60, 6);
            f998p0.append(61, 7);
            f998p0.append(30, 17);
            f998p0.append(31, 18);
            f998p0.append(32, 19);
            f998p0.append(0, 26);
            f998p0.append(47, 31);
            f998p0.append(48, 32);
            f998p0.append(29, 10);
            f998p0.append(28, 9);
            f998p0.append(65, 13);
            f998p0.append(68, 16);
            f998p0.append(66, 14);
            f998p0.append(63, 11);
            f998p0.append(67, 15);
            f998p0.append(64, 12);
            f998p0.append(54, 38);
            f998p0.append(40, 37);
            f998p0.append(39, 39);
            f998p0.append(53, 40);
            f998p0.append(38, 20);
            f998p0.append(52, 36);
            f998p0.append(27, 5);
            f998p0.append(41, 76);
            f998p0.append(49, 76);
            f998p0.append(44, 76);
            f998p0.append(21, 76);
            f998p0.append(17, 76);
            f998p0.append(3, 23);
            f998p0.append(5, 27);
            f998p0.append(7, 30);
            f998p0.append(8, 8);
            f998p0.append(4, 33);
            f998p0.append(6, 2);
            f998p0.append(1, 22);
            f998p0.append(2, 21);
            f998p0.append(55, 41);
            f998p0.append(33, 42);
            f998p0.append(16, 41);
            f998p0.append(15, 42);
            f998p0.append(70, 97);
            f998p0.append(24, 61);
            f998p0.append(26, 62);
            f998p0.append(25, 63);
            f998p0.append(59, 69);
            f998p0.append(37, 70);
            f998p0.append(12, 71);
            f998p0.append(10, 72);
            f998p0.append(11, 73);
            f998p0.append(13, 74);
            f998p0.append(9, 75);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.e.f4885f);
            this.f1001b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = f998p0.get(index);
                if (i4 == 80) {
                    this.f1022l0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1022l0);
                } else if (i4 == 81) {
                    this.f1024m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1024m0);
                } else if (i4 != 97) {
                    switch (i4) {
                        case 1:
                            int i5 = this.f1029p;
                            int[] iArr = b.f973d;
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i5);
                            if (resourceId == -1) {
                                resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1029p = resourceId;
                            break;
                        case 2:
                            this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 3:
                            int i6 = this.f1027o;
                            int[] iArr2 = b.f973d;
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, i6);
                            if (resourceId2 == -1) {
                                resourceId2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1027o = resourceId2;
                            break;
                        case 4:
                            int i7 = this.f1025n;
                            int[] iArr3 = b.f973d;
                            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, i7);
                            if (resourceId3 == -1) {
                                resourceId3 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1025n = resourceId3;
                            break;
                        case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                            this.f1038y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.C);
                            break;
                        case 7:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                            break;
                        case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 9:
                            int i8 = this.f1035v;
                            int[] iArr4 = b.f973d;
                            int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, i8);
                            if (resourceId4 == -1) {
                                resourceId4 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1035v = resourceId4;
                            break;
                        case 10:
                            int i9 = this.f1034u;
                            int[] iArr5 = b.f973d;
                            int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, i9);
                            if (resourceId5 == -1) {
                                resourceId5 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1034u = resourceId5;
                            break;
                        case 11:
                            this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                            break;
                        case 12:
                            this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                            break;
                        case 13:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 14:
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 15:
                            this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                            break;
                        case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 17:
                            this.f1007e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1007e);
                            break;
                        case 18:
                            this.f1009f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1009f);
                            break;
                        case 19:
                            this.f1011g = typedArrayObtainStyledAttributes.getFloat(index, this.f1011g);
                            break;
                        case 20:
                            this.f1036w = typedArrayObtainStyledAttributes.getFloat(index, this.f1036w);
                            break;
                        case 21:
                            this.f1005d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1005d);
                            break;
                        case 22:
                            this.f1003c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1003c);
                            break;
                        case 23:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 24:
                            int i10 = this.f1013h;
                            int[] iArr6 = b.f973d;
                            int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, i10);
                            if (resourceId6 == -1) {
                                resourceId6 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1013h = resourceId6;
                            break;
                        case 25:
                            int i11 = this.f1015i;
                            int[] iArr7 = b.f973d;
                            int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, i11);
                            if (resourceId7 == -1) {
                                resourceId7 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1015i = resourceId7;
                            break;
                        case 26:
                            this.E = typedArrayObtainStyledAttributes.getInt(index, this.E);
                            break;
                        case 27:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 28:
                            int i12 = this.f1017j;
                            int[] iArr8 = b.f973d;
                            int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, i12);
                            if (resourceId8 == -1) {
                                resourceId8 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1017j = resourceId8;
                            break;
                        case 29:
                            int i13 = this.f1019k;
                            int[] iArr9 = b.f973d;
                            int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, i13);
                            if (resourceId9 == -1) {
                                resourceId9 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1019k = resourceId9;
                            break;
                        case 30:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 31:
                            int i14 = this.f1032s;
                            int[] iArr10 = b.f973d;
                            int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, i14);
                            if (resourceId10 == -1) {
                                resourceId10 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1032s = resourceId10;
                            break;
                        case FileHelper.FILESYSTEM_FIND_KEEP_ARRAY /* 32 */:
                            int i15 = this.f1033t;
                            int[] iArr11 = b.f973d;
                            int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, i15);
                            if (resourceId11 == -1) {
                                resourceId11 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1033t = resourceId11;
                            break;
                        case 33:
                            this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 34:
                            int i16 = this.f1023m;
                            int[] iArr12 = b.f973d;
                            int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, i16);
                            if (resourceId12 == -1) {
                                resourceId12 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1023m = resourceId12;
                            break;
                        case 35:
                            int i17 = this.f1021l;
                            int[] iArr13 = b.f973d;
                            int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, i17);
                            if (resourceId13 == -1) {
                                resourceId13 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f1021l = resourceId13;
                            break;
                        case 36:
                            this.f1037x = typedArrayObtainStyledAttributes.getFloat(index, this.f1037x);
                            break;
                        case 37:
                            this.U = typedArrayObtainStyledAttributes.getFloat(index, this.U);
                            break;
                        case 38:
                            this.T = typedArrayObtainStyledAttributes.getFloat(index, this.T);
                            break;
                        case 39:
                            this.V = typedArrayObtainStyledAttributes.getInt(index, this.V);
                            break;
                        case 40:
                            this.W = typedArrayObtainStyledAttributes.getInt(index, this.W);
                            break;
                        case 41:
                            b.g(this, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 42:
                            b.g(this, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        default:
                            switch (i4) {
                                case 54:
                                    this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                                    break;
                                case 55:
                                    this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                                    break;
                                case 56:
                                    this.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Z);
                                    break;
                                case 57:
                                    this.f1000a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1000a0);
                                    break;
                                case 58:
                                    this.f1002b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1002b0);
                                    break;
                                case 59:
                                    this.f1004c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1004c0);
                                    break;
                                default:
                                    switch (i4) {
                                        case 61:
                                            int i18 = this.f1039z;
                                            int[] iArr14 = b.f973d;
                                            int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, i18);
                                            if (resourceId14 == -1) {
                                                resourceId14 = typedArrayObtainStyledAttributes.getInt(index, -1);
                                            }
                                            this.f1039z = resourceId14;
                                            break;
                                        case 62:
                                            this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                                            break;
                                        case 63:
                                            this.B = typedArrayObtainStyledAttributes.getFloat(index, this.B);
                                            break;
                                        default:
                                            switch (i4) {
                                                case 69:
                                                    this.f1006d0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f1008e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f1010f0 = typedArrayObtainStyledAttributes.getInt(index, this.f1010f0);
                                                    break;
                                                case 73:
                                                    this.f1012g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1012g0);
                                                    break;
                                                case 74:
                                                    this.f1018j0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f1026n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1026n0);
                                                    break;
                                                case 76:
                                                    StringBuilder sbA = android.support.v4.media.b.a("unused attribute 0x");
                                                    sbA.append(Integer.toHexString(index));
                                                    sbA.append("   ");
                                                    sbA.append(f998p0.get(index));
                                                    Log.w("ConstraintSet", sbA.toString());
                                                    break;
                                                case 77:
                                                    this.f1020k0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    switch (i4) {
                                                        case 91:
                                                            int i19 = this.f1030q;
                                                            int[] iArr15 = b.f973d;
                                                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, i19);
                                                            if (resourceId15 == -1) {
                                                                resourceId15 = typedArrayObtainStyledAttributes.getInt(index, -1);
                                                            }
                                                            this.f1030q = resourceId15;
                                                            break;
                                                        case 92:
                                                            int i20 = this.f1031r;
                                                            int[] iArr16 = b.f973d;
                                                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, i20);
                                                            if (resourceId16 == -1) {
                                                                resourceId16 = typedArrayObtainStyledAttributes.getInt(index, -1);
                                                            }
                                                            this.f1031r = resourceId16;
                                                            break;
                                                        case 93:
                                                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                                                            break;
                                                        case 94:
                                                            this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                                                            break;
                                                        default:
                                                            StringBuilder sbA2 = android.support.v4.media.b.a("Unknown attribute 0x");
                                                            sbA2.append(Integer.toHexString(index));
                                                            sbA2.append("   ");
                                                            sbA2.append(f998p0.get(index));
                                                            Log.w("ConstraintSet", sbA2.toString());
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f1028o0 = typedArrayObtainStyledAttributes.getInt(index, this.f1028o0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static SparseIntArray f1040o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1041a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1042b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1043c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f1044d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1045e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1046f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1047g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1048h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f1049i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f1050j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1051k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f1052l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1053m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1054n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1040o = sparseIntArray;
            sparseIntArray.append(3, 1);
            f1040o.append(5, 2);
            f1040o.append(9, 3);
            f1040o.append(2, 4);
            f1040o.append(1, 5);
            f1040o.append(0, 6);
            f1040o.append(4, 7);
            f1040o.append(8, 8);
            f1040o.append(7, 9);
            f1040o.append(6, 10);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.e.f4886g);
            this.f1041a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                switch (f1040o.get(index)) {
                    case 1:
                        this.f1049i = typedArrayObtainStyledAttributes.getFloat(index, this.f1049i);
                        break;
                    case 2:
                        this.f1045e = typedArrayObtainStyledAttributes.getInt(index, this.f1045e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f1044d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f1044d = q.a.f4593c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f1046f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        int i4 = this.f1042b;
                        int[] iArr = b.f973d;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i4);
                        if (resourceId == -1) {
                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        this.f1042b = resourceId;
                        break;
                    case 6:
                        this.f1043c = typedArrayObtainStyledAttributes.getInteger(index, this.f1043c);
                        break;
                    case 7:
                        this.f1047g = typedArrayObtainStyledAttributes.getFloat(index, this.f1047g);
                        break;
                    case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        this.f1051k = typedArrayObtainStyledAttributes.getInteger(index, this.f1051k);
                        break;
                    case 9:
                        this.f1050j = typedArrayObtainStyledAttributes.getFloat(index, this.f1050j);
                        break;
                    case 10:
                        int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f1054n = resourceId2;
                            if (resourceId2 != -1) {
                                this.f1053m = -2;
                            }
                        } else if (i5 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f1052l = string;
                            if (string.indexOf("/") > 0) {
                                this.f1054n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f1053m = -2;
                            } else {
                                this.f1053m = -1;
                            }
                        } else {
                            this.f1053m = typedArrayObtainStyledAttributes.getInteger(index, this.f1054n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1055a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1056b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1057c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1058d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1059e = Float.NaN;

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.e.f4888i);
            this.f1055a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 1) {
                    this.f1058d = typedArrayObtainStyledAttributes.getFloat(index, this.f1058d);
                } else if (index == 0) {
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, this.f1056b);
                    this.f1056b = i4;
                    int[] iArr = b.f973d;
                    this.f1056b = b.f973d[i4];
                } else if (index == 4) {
                    this.f1057c = typedArrayObtainStyledAttributes.getInt(index, this.f1057c);
                } else if (index == 3) {
                    this.f1059e = typedArrayObtainStyledAttributes.getFloat(index, this.f1059e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static SparseIntArray f1060o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1061a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1062b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1063c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1064d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1065e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1066f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1067g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f1068h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1069i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f1070j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f1071k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f1072l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f1073m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f1074n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1060o = sparseIntArray;
            sparseIntArray.append(6, 1);
            f1060o.append(7, 2);
            f1060o.append(8, 3);
            f1060o.append(4, 4);
            f1060o.append(5, 5);
            f1060o.append(0, 6);
            f1060o.append(1, 7);
            f1060o.append(2, 8);
            f1060o.append(3, 9);
            f1060o.append(9, 10);
            f1060o.append(10, 11);
            f1060o.append(11, 12);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.e.f4890k);
            this.f1061a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                switch (f1060o.get(index)) {
                    case 1:
                        this.f1062b = typedArrayObtainStyledAttributes.getFloat(index, this.f1062b);
                        break;
                    case 2:
                        this.f1063c = typedArrayObtainStyledAttributes.getFloat(index, this.f1063c);
                        break;
                    case 3:
                        this.f1064d = typedArrayObtainStyledAttributes.getFloat(index, this.f1064d);
                        break;
                    case 4:
                        this.f1065e = typedArrayObtainStyledAttributes.getFloat(index, this.f1065e);
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        this.f1066f = typedArrayObtainStyledAttributes.getFloat(index, this.f1066f);
                        break;
                    case 6:
                        this.f1067g = typedArrayObtainStyledAttributes.getDimension(index, this.f1067g);
                        break;
                    case 7:
                        this.f1068h = typedArrayObtainStyledAttributes.getDimension(index, this.f1068h);
                        break;
                    case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        this.f1070j = typedArrayObtainStyledAttributes.getDimension(index, this.f1070j);
                        break;
                    case 9:
                        this.f1071k = typedArrayObtainStyledAttributes.getDimension(index, this.f1071k);
                        break;
                    case 10:
                        this.f1072l = typedArrayObtainStyledAttributes.getDimension(index, this.f1072l);
                        break;
                    case 11:
                        this.f1073m = true;
                        this.f1074n = typedArrayObtainStyledAttributes.getDimension(index, this.f1074n);
                        break;
                    case 12:
                        int i4 = this.f1069i;
                        int[] iArr = b.f973d;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i4);
                        if (resourceId == -1) {
                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        this.f1069i = resourceId;
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f974e.append(81, 25);
        f974e.append(82, 26);
        f974e.append(84, 29);
        f974e.append(85, 30);
        f974e.append(91, 36);
        f974e.append(90, 35);
        f974e.append(62, 4);
        f974e.append(61, 3);
        f974e.append(57, 1);
        f974e.append(59, 91);
        f974e.append(58, 92);
        f974e.append(100, 6);
        f974e.append(101, 7);
        f974e.append(69, 17);
        f974e.append(70, 18);
        f974e.append(71, 19);
        f974e.append(0, 27);
        f974e.append(86, 32);
        f974e.append(87, 33);
        f974e.append(68, 10);
        f974e.append(67, 9);
        f974e.append(105, 13);
        f974e.append(108, 16);
        f974e.append(106, 14);
        f974e.append(103, 11);
        f974e.append(107, 15);
        f974e.append(104, 12);
        f974e.append(94, 40);
        f974e.append(79, 39);
        f974e.append(78, 41);
        f974e.append(93, 42);
        f974e.append(77, 20);
        f974e.append(92, 37);
        f974e.append(66, 5);
        f974e.append(80, 87);
        f974e.append(89, 87);
        f974e.append(83, 87);
        f974e.append(60, 87);
        f974e.append(56, 87);
        f974e.append(5, 24);
        f974e.append(7, 28);
        f974e.append(23, 31);
        f974e.append(24, 8);
        f974e.append(6, 34);
        f974e.append(8, 2);
        f974e.append(3, 23);
        f974e.append(4, 21);
        f974e.append(95, 95);
        f974e.append(72, 96);
        f974e.append(2, 22);
        f974e.append(13, 43);
        f974e.append(26, 44);
        f974e.append(21, 45);
        f974e.append(22, 46);
        f974e.append(20, 60);
        f974e.append(18, 47);
        f974e.append(19, 48);
        f974e.append(14, 49);
        f974e.append(15, 50);
        f974e.append(16, 51);
        f974e.append(17, 52);
        f974e.append(25, 53);
        f974e.append(96, 54);
        f974e.append(73, 55);
        f974e.append(97, 56);
        f974e.append(74, 57);
        f974e.append(98, 58);
        f974e.append(75, 59);
        f974e.append(63, 61);
        f974e.append(65, 62);
        f974e.append(64, 63);
        f974e.append(28, 64);
        f974e.append(120, 65);
        f974e.append(35, 66);
        f974e.append(121, 67);
        f974e.append(112, 79);
        f974e.append(1, 38);
        f974e.append(111, 68);
        f974e.append(99, 69);
        f974e.append(76, 70);
        f974e.append(110, 97);
        f974e.append(32, 71);
        f974e.append(30, 72);
        f974e.append(31, 73);
        f974e.append(33, 74);
        f974e.append(29, 75);
        f974e.append(113, 76);
        f974e.append(88, 77);
        f974e.append(122, 78);
        f974e.append(55, 80);
        f974e.append(54, 81);
        f974e.append(115, 82);
        f974e.append(119, 83);
        f974e.append(118, 84);
        f974e.append(117, 85);
        f974e.append(116, 86);
        f975f.append(84, 6);
        f975f.append(84, 7);
        f975f.append(0, 27);
        f975f.append(88, 13);
        f975f.append(91, 16);
        f975f.append(89, 14);
        f975f.append(86, 11);
        f975f.append(90, 15);
        f975f.append(87, 12);
        f975f.append(77, 40);
        f975f.append(70, 39);
        f975f.append(69, 41);
        f975f.append(76, 42);
        f975f.append(68, 20);
        f975f.append(75, 37);
        f975f.append(59, 5);
        f975f.append(71, 87);
        f975f.append(74, 87);
        f975f.append(72, 87);
        f975f.append(56, 87);
        f975f.append(55, 87);
        f975f.append(5, 24);
        f975f.append(7, 28);
        f975f.append(23, 31);
        f975f.append(24, 8);
        f975f.append(6, 34);
        f975f.append(8, 2);
        f975f.append(3, 23);
        f975f.append(4, 21);
        f975f.append(78, 95);
        f975f.append(63, 96);
        f975f.append(2, 22);
        f975f.append(13, 43);
        f975f.append(26, 44);
        f975f.append(21, 45);
        f975f.append(22, 46);
        f975f.append(20, 60);
        f975f.append(18, 47);
        f975f.append(19, 48);
        f975f.append(14, 49);
        f975f.append(15, 50);
        f975f.append(16, 51);
        f975f.append(17, 52);
        f975f.append(25, 53);
        f975f.append(79, 54);
        f975f.append(64, 55);
        f975f.append(80, 56);
        f975f.append(65, 57);
        f975f.append(81, 58);
        f975f.append(66, 59);
        f975f.append(58, 62);
        f975f.append(57, 63);
        f975f.append(28, 64);
        f975f.append(104, 65);
        f975f.append(34, 66);
        f975f.append(105, 67);
        f975f.append(95, 79);
        f975f.append(1, 38);
        f975f.append(96, 98);
        f975f.append(94, 68);
        f975f.append(82, 69);
        f975f.append(67, 70);
        f975f.append(32, 71);
        f975f.append(30, 72);
        f975f.append(31, 73);
        f975f.append(33, 74);
        f975f.append(29, 75);
        f975f.append(97, 76);
        f975f.append(73, 77);
        f975f.append(106, 78);
        f975f.append(54, 80);
        f975f.append(53, 81);
        f975f.append(99, 82);
        f975f.append(103, 83);
        f975f.append(102, 84);
        f975f.append(101, 85);
        f975f.append(100, 86);
        f975f.append(93, 97);
    }

    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    public static void g(Object obj, TypedArray typedArray, int i3, int i4) {
        int dimensionPixelSize;
        a.C0011a c0011a;
        C0012b c0012b;
        ConstraintLayout.a aVar;
        if (obj == null) {
            return;
        }
        int i5 = typedArray.peekValue(i3).type;
        boolean z3 = true;
        int i6 = 0;
        if (i5 != 3) {
            if (i5 != 5) {
                dimensionPixelSize = typedArray.getInt(i3, 0);
                if (dimensionPixelSize == -4) {
                    i6 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z3 = false;
                }
                if (obj instanceof ConstraintLayout.a) {
                    aVar = (ConstraintLayout.a) obj;
                    if (i4 == 0) {
                        ((ViewGroup.MarginLayoutParams) aVar).width = i6;
                        aVar.V = z3;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) aVar).height = i6;
                        aVar.W = z3;
                        return;
                    }
                }
                if (obj instanceof C0012b) {
                    c0012b = (C0012b) obj;
                    if (i4 == 0) {
                        c0012b.f1003c = i6;
                        c0012b.f1022l0 = z3;
                        return;
                    } else {
                        c0012b.f1005d = i6;
                        c0012b.f1024m0 = z3;
                        return;
                    }
                }
                if (obj instanceof a.C0011a) {
                    c0011a = (a.C0011a) obj;
                    if (i4 == 0) {
                        c0011a.b(23, i6);
                        c0011a.d(80, z3);
                        return;
                    } else {
                        c0011a.b(21, i6);
                        c0011a.d(81, z3);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i3, 0);
            z3 = false;
            i6 = dimensionPixelSize;
            if (obj instanceof ConstraintLayout.a) {
                aVar = (ConstraintLayout.a) obj;
                if (i4 == 0) {
                    ((ViewGroup.MarginLayoutParams) aVar).width = i6;
                    aVar.V = z3;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) aVar).height = i6;
                    aVar.W = z3;
                    return;
                }
            }
            if (obj instanceof C0012b) {
                c0012b = (C0012b) obj;
                if (i4 == 0) {
                    c0012b.f1003c = i6;
                    c0012b.f1022l0 = z3;
                    return;
                } else {
                    c0012b.f1005d = i6;
                    c0012b.f1024m0 = z3;
                    return;
                }
            }
            if (obj instanceof a.C0011a) {
                c0011a = (a.C0011a) obj;
                if (i4 == 0) {
                    c0011a.b(23, i6);
                    c0011a.d(80, z3);
                    return;
                } else {
                    c0011a.b(21, i6);
                    c0011a.d(81, z3);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i3);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.a) {
                    ConstraintLayout.a aVar2 = (ConstraintLayout.a) obj;
                    if (i4 == 0) {
                        ((ViewGroup.MarginLayoutParams) aVar2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) aVar2).height = 0;
                    }
                    h(aVar2, strTrim2);
                    return;
                }
                if (obj instanceof C0012b) {
                    ((C0012b) obj).f1038y = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0011a) {
                        ((a.C0011a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f4 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.a) {
                        ConstraintLayout.a aVar3 = (ConstraintLayout.a) obj;
                        if (i4 == 0) {
                            ((ViewGroup.MarginLayoutParams) aVar3).width = 0;
                            aVar3.G = f4;
                        } else {
                            ((ViewGroup.MarginLayoutParams) aVar3).height = 0;
                            aVar3.H = f4;
                        }
                    } else if (obj instanceof C0012b) {
                        C0012b c0012b2 = (C0012b) obj;
                        if (i4 == 0) {
                            c0012b2.f1003c = 0;
                            c0012b2.U = f4;
                        } else {
                            c0012b2.f1005d = 0;
                            c0012b2.T = f4;
                        }
                    } else if (obj instanceof a.C0011a) {
                        a.C0011a c0011a2 = (a.C0011a) obj;
                        if (i4 == 0) {
                            c0011a2.b(23, 0);
                            c0011a2.a(39, f4);
                        } else {
                            c0011a2.b(21, 0);
                            c0011a2.a(40, f4);
                        }
                    }
                } else {
                    if (!"parent".equalsIgnoreCase(strTrim)) {
                        return;
                    }
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.a) {
                        ConstraintLayout.a aVar4 = (ConstraintLayout.a) obj;
                        if (i4 == 0) {
                            ((ViewGroup.MarginLayoutParams) aVar4).width = 0;
                            aVar4.Q = fMax;
                            aVar4.K = 2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) aVar4).height = 0;
                            aVar4.R = fMax;
                            aVar4.L = 2;
                        }
                    } else if (obj instanceof C0012b) {
                        C0012b c0012b3 = (C0012b) obj;
                        if (i4 == 0) {
                            c0012b3.f1003c = 0;
                            c0012b3.f1006d0 = fMax;
                            c0012b3.X = 2;
                        } else {
                            c0012b3.f1005d = 0;
                            c0012b3.f1008e0 = fMax;
                            c0012b3.Y = 2;
                        }
                    } else if (obj instanceof a.C0011a) {
                        a.C0011a c0011a3 = (a.C0011a) obj;
                        if (i4 == 0) {
                            c0011a3.b(23, 0);
                            c0011a3.b(54, 2);
                        } else {
                            c0011a3.b(21, 0);
                            c0011a3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void h(ConstraintLayout.a aVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i3 = 0;
            int i4 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i3 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i4 = i3;
                i3 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i3);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i3, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f4 = Float.parseFloat(strSubstring3);
                        float f5 = Float.parseFloat(strSubstring4);
                        if (f4 > 0.0f && f5 > 0.0f) {
                            if (i4 == 1) {
                                Math.abs(f5 / f4);
                            } else {
                                Math.abs(f4 / f5);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        aVar.F = str;
    }

    public void a(ConstraintLayout constraintLayout) {
        b(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void b(ConstraintLayout constraintLayout, boolean z3) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f978c.keySet());
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = constraintLayout.getChildAt(i3);
            int id = childAt.getId();
            if (!this.f978c.containsKey(Integer.valueOf(id))) {
                StringBuilder sbA = android.support.v4.media.b.a("id unknown ");
                sbA.append(t.a.b(childAt));
                Log.w("ConstraintSet", sbA.toString());
            } else {
                if (this.f977b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f978c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.f978c.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f982d.f1014h0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(aVar.f982d.f1010f0);
                                barrier.setMargin(aVar.f982d.f1012g0);
                                barrier.setAllowsGoneWidget(aVar.f982d.f1026n0);
                                C0012b c0012b = aVar.f982d;
                                int[] iArr = c0012b.f1016i0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = c0012b.f1018j0;
                                    if (str != null) {
                                        c0012b.f1016i0 = d(barrier, str);
                                        barrier.setReferencedIds(aVar.f982d.f1016i0);
                                    }
                                }
                            }
                            ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
                            aVar2.a();
                            aVar.a(aVar2);
                            if (z3) {
                                u.a.b(childAt, aVar.f984f);
                            }
                            childAt.setLayoutParams(aVar2);
                            d dVar = aVar.f980b;
                            if (dVar.f1057c == 0) {
                                childAt.setVisibility(dVar.f1056b);
                            }
                            childAt.setAlpha(aVar.f980b.f1058d);
                            childAt.setRotation(aVar.f983e.f1062b);
                            childAt.setRotationX(aVar.f983e.f1063c);
                            childAt.setRotationY(aVar.f983e.f1064d);
                            childAt.setScaleX(aVar.f983e.f1065e);
                            childAt.setScaleY(aVar.f983e.f1066f);
                            e eVar = aVar.f983e;
                            if (eVar.f1069i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f983e.f1069i);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f1067g)) {
                                    childAt.setPivotX(aVar.f983e.f1067g);
                                }
                                if (!Float.isNaN(aVar.f983e.f1068h)) {
                                    childAt.setPivotY(aVar.f983e.f1068h);
                                }
                            }
                            childAt.setTranslationX(aVar.f983e.f1070j);
                            childAt.setTranslationY(aVar.f983e.f1071k);
                            childAt.setTranslationZ(aVar.f983e.f1072l);
                            e eVar2 = aVar.f983e;
                            if (eVar2.f1073m) {
                                childAt.setElevation(eVar2.f1074n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar3 = this.f978c.get(num);
            if (aVar3 != null) {
                if (aVar3.f982d.f1014h0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    C0012b c0012b2 = aVar3.f982d;
                    int[] iArr2 = c0012b2.f1016i0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = c0012b2.f1018j0;
                        if (str2 != null) {
                            c0012b2.f1016i0 = d(barrier2, str2);
                            barrier2.setReferencedIds(aVar3.f982d.f1016i0);
                        }
                    }
                    barrier2.setType(aVar3.f982d.f1010f0);
                    barrier2.setMargin(aVar3.f982d.f1012g0);
                    ConstraintLayout.a aVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.k();
                    aVar3.a(aVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, aVarGenerateDefaultLayoutParams);
                }
                if (aVar3.f982d.f999a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.a aVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar3.a(aVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, aVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof androidx.constraintlayout.widget.a) {
                ((androidx.constraintlayout.widget.a) childAt2).g(constraintLayout);
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        bVar.f978c.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            ConstraintLayout.a aVar = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f977b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!bVar.f978c.containsKey(Integer.valueOf(id))) {
                bVar.f978c.put(Integer.valueOf(id), new a());
            }
            a aVar2 = bVar.f978c.get(Integer.valueOf(id));
            if (aVar2 != null) {
                HashMap<String, u.a> map = bVar.f976a;
                HashMap<String, u.a> map2 = new HashMap<>();
                Class<?> cls = childAt.getClass();
                for (String str : map.keySet()) {
                    u.a aVar3 = map.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map2.put(str, new u.a(aVar3, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            try {
                                map2.put(str, new u.a(aVar3, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                            } catch (IllegalAccessException e4) {
                                e = e4;
                                e.printStackTrace();
                            } catch (NoSuchMethodException e5) {
                                e = e5;
                                e.printStackTrace();
                            } catch (InvocationTargetException e6) {
                                e = e6;
                                e.printStackTrace();
                            }
                        }
                    } catch (IllegalAccessException e7) {
                        e = e7;
                    } catch (NoSuchMethodException e8) {
                        e = e8;
                    } catch (InvocationTargetException e9) {
                        e = e9;
                    }
                }
                aVar2.f984f = map2;
                aVar2.b(id, aVar);
                aVar2.f980b.f1056b = childAt.getVisibility();
                aVar2.f980b.f1058d = childAt.getAlpha();
                aVar2.f983e.f1062b = childAt.getRotation();
                aVar2.f983e.f1063c = childAt.getRotationX();
                aVar2.f983e.f1064d = childAt.getRotationY();
                aVar2.f983e.f1065e = childAt.getScaleX();
                aVar2.f983e.f1066f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar2.f983e;
                    eVar.f1067g = pivotX;
                    eVar.f1068h = pivotY;
                }
                aVar2.f983e.f1070j = childAt.getTranslationX();
                aVar2.f983e.f1071k = childAt.getTranslationY();
                aVar2.f983e.f1072l = childAt.getTranslationZ();
                e eVar2 = aVar2.f983e;
                if (eVar2.f1073m) {
                    eVar2.f1074n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar2.f982d.f1026n0 = barrier.getAllowsGoneWidget();
                    aVar2.f982d.f1016i0 = barrier.getReferencedIds();
                    aVar2.f982d.f1010f0 = barrier.getType();
                    aVar2.f982d.f1012g0 = barrier.getMargin();
                }
            }
            i3++;
            bVar = this;
        }
    }

    public final int[] d(View view, String str) {
        int iIntValue;
        Object objC;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i3 = 0;
        int i4 = 0;
        while (i3 < strArrSplit.length) {
            String strTrim = strArrSplit[i3].trim();
            try {
                iIntValue = u.d.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objC = ((ConstraintLayout) view.getParent()).c(0, strTrim)) != null && (objC instanceof Integer)) {
                iIntValue = ((Integer) objC).intValue();
            }
            iArr[i4] = iIntValue;
            i3++;
            i4++;
        }
        return i4 != strArrSplit.length ? Arrays.copyOf(iArr, i4) : iArr;
    }

    public final a e(Context context, AttributeSet attributeSet, boolean z3) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3 ? u.e.f4882c : u.e.f4880a);
        int i3 = 3;
        int i4 = 0;
        if (z3) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            a.C0011a c0011a = new a.C0011a();
            aVar.f985g = c0011a;
            aVar.f981c.f1041a = false;
            aVar.f982d.f1001b = false;
            aVar.f980b.f1055a = false;
            aVar.f983e.f1061a = false;
            int i5 = 1;
            int i6 = 0;
            while (i4 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i4);
                switch (f975f.get(index)) {
                    case 2:
                        c0011a.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.I));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case FileHelper.FILESYSTEM_FIND_KEEP_ARRAY /* 32 */:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sbA = android.support.v4.media.b.a("Unknown attribute 0x");
                        sbA.append(Integer.toHexString(index));
                        sbA.append("   ");
                        sbA.append(f974e.get(index));
                        Log.w("ConstraintSet", sbA.toString());
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        c0011a.c(5, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 6:
                        c0011a.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, aVar.f982d.C));
                        break;
                    case 7:
                        c0011a.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, aVar.f982d.D));
                        break;
                    case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        c0011a.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.J));
                        break;
                    case 11:
                        c0011a.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.P));
                        break;
                    case 12:
                        c0011a.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.Q));
                        break;
                    case 13:
                        c0011a.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.M));
                        break;
                    case 14:
                        c0011a.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.O));
                        break;
                    case 15:
                        c0011a.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.R));
                        break;
                    case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                        c0011a.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.N));
                        break;
                    case 17:
                        c0011a.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, aVar.f982d.f1007e));
                        break;
                    case 18:
                        c0011a.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, aVar.f982d.f1009f));
                        break;
                    case 19:
                        c0011a.a(19, typedArrayObtainStyledAttributes.getFloat(index, aVar.f982d.f1011g));
                        break;
                    case 20:
                        c0011a.a(20, typedArrayObtainStyledAttributes.getFloat(index, aVar.f982d.f1036w));
                        break;
                    case 21:
                        c0011a.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, aVar.f982d.f1005d));
                        break;
                    case 22:
                        c0011a.b(22, f973d[typedArrayObtainStyledAttributes.getInt(index, aVar.f980b.f1056b)]);
                        break;
                    case 23:
                        c0011a.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, aVar.f982d.f1003c));
                        break;
                    case 24:
                        c0011a.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.F));
                        break;
                    case 27:
                        c0011a.b(27, typedArrayObtainStyledAttributes.getInt(index, aVar.f982d.E));
                        break;
                    case 28:
                        c0011a.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.G));
                        break;
                    case 31:
                        c0011a.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.K));
                        break;
                    case 34:
                        c0011a.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.H));
                        break;
                    case 37:
                        c0011a.a(37, typedArrayObtainStyledAttributes.getFloat(index, aVar.f982d.f1037x));
                        break;
                    case 38:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f979a);
                        aVar.f979a = resourceId;
                        c0011a.b(38, resourceId);
                        break;
                    case 39:
                        c0011a.a(39, typedArrayObtainStyledAttributes.getFloat(index, aVar.f982d.U));
                        break;
                    case 40:
                        c0011a.a(40, typedArrayObtainStyledAttributes.getFloat(index, aVar.f982d.T));
                        break;
                    case 41:
                        c0011a.b(41, typedArrayObtainStyledAttributes.getInt(index, aVar.f982d.V));
                        break;
                    case 42:
                        c0011a.b(42, typedArrayObtainStyledAttributes.getInt(index, aVar.f982d.W));
                        break;
                    case 43:
                        c0011a.a(43, typedArrayObtainStyledAttributes.getFloat(index, aVar.f980b.f1058d));
                        break;
                    case 44:
                        c0011a.d(44, true);
                        c0011a.a(44, typedArrayObtainStyledAttributes.getDimension(index, aVar.f983e.f1074n));
                        break;
                    case 45:
                        c0011a.a(45, typedArrayObtainStyledAttributes.getFloat(index, aVar.f983e.f1063c));
                        break;
                    case 46:
                        c0011a.a(46, typedArrayObtainStyledAttributes.getFloat(index, aVar.f983e.f1064d));
                        break;
                    case 47:
                        c0011a.a(47, typedArrayObtainStyledAttributes.getFloat(index, aVar.f983e.f1065e));
                        break;
                    case 48:
                        c0011a.a(48, typedArrayObtainStyledAttributes.getFloat(index, aVar.f983e.f1066f));
                        break;
                    case 49:
                        c0011a.a(49, typedArrayObtainStyledAttributes.getDimension(index, aVar.f983e.f1067g));
                        break;
                    case 50:
                        c0011a.a(50, typedArrayObtainStyledAttributes.getDimension(index, aVar.f983e.f1068h));
                        break;
                    case 51:
                        c0011a.a(51, typedArrayObtainStyledAttributes.getDimension(index, aVar.f983e.f1070j));
                        break;
                    case 52:
                        c0011a.a(52, typedArrayObtainStyledAttributes.getDimension(index, aVar.f983e.f1071k));
                        break;
                    case 53:
                        c0011a.a(53, typedArrayObtainStyledAttributes.getDimension(index, aVar.f983e.f1072l));
                        break;
                    case 54:
                        c0011a.b(54, typedArrayObtainStyledAttributes.getInt(index, aVar.f982d.X));
                        break;
                    case 55:
                        c0011a.b(55, typedArrayObtainStyledAttributes.getInt(index, aVar.f982d.Y));
                        break;
                    case 56:
                        c0011a.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.Z));
                        break;
                    case 57:
                        c0011a.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.f1000a0));
                        break;
                    case 58:
                        c0011a.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.f1002b0));
                        break;
                    case 59:
                        c0011a.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.f1004c0));
                        break;
                    case 60:
                        c0011a.a(60, typedArrayObtainStyledAttributes.getFloat(index, aVar.f983e.f1062b));
                        break;
                    case 62:
                        c0011a.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.A));
                        break;
                    case 63:
                        c0011a.a(63, typedArrayObtainStyledAttributes.getFloat(index, aVar.f982d.B));
                        break;
                    case 64:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f981c.f1042b);
                        if (resourceId2 == -1) {
                            resourceId2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        c0011a.b(64, resourceId2);
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            c0011a.c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            c0011a.c(65, q.a.f4593c[typedArrayObtainStyledAttributes.getInteger(index, i6)]);
                        }
                        break;
                    case 66:
                        c0011a.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        c0011a.a(67, typedArrayObtainStyledAttributes.getFloat(index, aVar.f981c.f1049i));
                        break;
                    case 68:
                        c0011a.a(68, typedArrayObtainStyledAttributes.getFloat(index, aVar.f980b.f1059e));
                        break;
                    case 69:
                        c0011a.a(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        c0011a.a(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        c0011a.b(72, typedArrayObtainStyledAttributes.getInt(index, aVar.f982d.f1010f0));
                        break;
                    case 73:
                        c0011a.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.f1012g0));
                        break;
                    case 74:
                        c0011a.c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        c0011a.d(75, typedArrayObtainStyledAttributes.getBoolean(index, aVar.f982d.f1026n0));
                        break;
                    case 76:
                        c0011a.b(76, typedArrayObtainStyledAttributes.getInt(index, aVar.f981c.f1045e));
                        break;
                    case 77:
                        c0011a.c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        c0011a.b(78, typedArrayObtainStyledAttributes.getInt(index, aVar.f980b.f1057c));
                        break;
                    case 79:
                        c0011a.a(79, typedArrayObtainStyledAttributes.getFloat(index, aVar.f981c.f1047g));
                        break;
                    case 80:
                        c0011a.d(80, typedArrayObtainStyledAttributes.getBoolean(index, aVar.f982d.f1022l0));
                        break;
                    case 81:
                        c0011a.d(81, typedArrayObtainStyledAttributes.getBoolean(index, aVar.f982d.f1024m0));
                        break;
                    case 82:
                        c0011a.b(82, typedArrayObtainStyledAttributes.getInteger(index, aVar.f981c.f1043c));
                        break;
                    case 83:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f983e.f1069i);
                        if (resourceId3 == -1) {
                            resourceId3 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        c0011a.b(83, resourceId3);
                        break;
                    case 84:
                        c0011a.b(84, typedArrayObtainStyledAttributes.getInteger(index, aVar.f981c.f1051k));
                        break;
                    case 85:
                        c0011a.a(85, typedArrayObtainStyledAttributes.getFloat(index, aVar.f981c.f1050j));
                        break;
                    case 86:
                        int i7 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i7 == i5) {
                            aVar.f981c.f1054n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            c0011a.b(89, aVar.f981c.f1054n);
                            c cVar = aVar.f981c;
                            if (cVar.f1054n != -1) {
                                cVar.f1053m = -2;
                                c0011a.b(88, -2);
                            }
                        } else if (i7 == 3) {
                            aVar.f981c.f1052l = typedArrayObtainStyledAttributes.getString(index);
                            c0011a.c(90, aVar.f981c.f1052l);
                            if (aVar.f981c.f1052l.indexOf("/") > 0) {
                                aVar.f981c.f1054n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                c0011a.b(89, aVar.f981c.f1054n);
                                aVar.f981c.f1053m = -2;
                                c0011a.b(88, -2);
                            } else {
                                aVar.f981c.f1053m = -1;
                                c0011a.b(88, -1);
                            }
                        } else {
                            c cVar2 = aVar.f981c;
                            cVar2.f1053m = typedArrayObtainStyledAttributes.getInteger(index, cVar2.f1054n);
                            c0011a.b(88, aVar.f981c.f1053m);
                        }
                        break;
                    case 87:
                        StringBuilder sbA2 = android.support.v4.media.b.a("unused attribute 0x");
                        sbA2.append(Integer.toHexString(index));
                        sbA2.append("   ");
                        sbA2.append(f974e.get(index));
                        Log.w("ConstraintSet", sbA2.toString());
                        break;
                    case 93:
                        c0011a.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.L));
                        break;
                    case 94:
                        c0011a.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, aVar.f982d.S));
                        break;
                    case 95:
                        g(c0011a, typedArrayObtainStyledAttributes, index, i6);
                        break;
                    case 96:
                        g(c0011a, typedArrayObtainStyledAttributes, index, i5);
                        break;
                    case 97:
                        c0011a.b(97, typedArrayObtainStyledAttributes.getInt(index, aVar.f982d.f1028o0));
                        break;
                    case 98:
                        int i8 = t.d.R;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == i3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            aVar.f979a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f979a);
                        }
                        break;
                }
                i4++;
                i3 = 3;
                i6 = 0;
                i5 = 1;
            }
        } else {
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount2; i9++) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index2 != 1 && 23 != index2 && 24 != index2) {
                    aVar.f981c.f1041a = true;
                    aVar.f982d.f1001b = true;
                    aVar.f980b.f1055a = true;
                    aVar.f983e.f1061a = true;
                }
                switch (f974e.get(index2)) {
                    case 1:
                        C0012b c0012b = aVar.f982d;
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b.f1029p);
                        if (resourceId4 == -1) {
                            resourceId4 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b.f1029p = resourceId4;
                        break;
                    case 2:
                        C0012b c0012b2 = aVar.f982d;
                        c0012b2.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b2.I);
                        break;
                    case 3:
                        C0012b c0012b3 = aVar.f982d;
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b3.f1027o);
                        if (resourceId5 == -1) {
                            resourceId5 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b3.f1027o = resourceId5;
                        break;
                    case 4:
                        C0012b c0012b4 = aVar.f982d;
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b4.f1025n);
                        if (resourceId6 == -1) {
                            resourceId6 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b4.f1025n = resourceId6;
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        aVar.f982d.f1038y = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 6:
                        C0012b c0012b5 = aVar.f982d;
                        c0012b5.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0012b5.C);
                        break;
                    case 7:
                        C0012b c0012b6 = aVar.f982d;
                        c0012b6.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0012b6.D);
                        break;
                    case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                        C0012b c0012b7 = aVar.f982d;
                        c0012b7.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b7.J);
                        break;
                    case 9:
                        C0012b c0012b8 = aVar.f982d;
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b8.f1035v);
                        if (resourceId7 == -1) {
                            resourceId7 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b8.f1035v = resourceId7;
                        break;
                    case 10:
                        C0012b c0012b9 = aVar.f982d;
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b9.f1034u);
                        if (resourceId8 == -1) {
                            resourceId8 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b9.f1034u = resourceId8;
                        break;
                    case 11:
                        C0012b c0012b10 = aVar.f982d;
                        c0012b10.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b10.P);
                        break;
                    case 12:
                        C0012b c0012b11 = aVar.f982d;
                        c0012b11.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b11.Q);
                        break;
                    case 13:
                        C0012b c0012b12 = aVar.f982d;
                        c0012b12.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b12.M);
                        break;
                    case 14:
                        C0012b c0012b13 = aVar.f982d;
                        c0012b13.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b13.O);
                        break;
                    case 15:
                        C0012b c0012b14 = aVar.f982d;
                        c0012b14.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b14.R);
                        break;
                    case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                        C0012b c0012b15 = aVar.f982d;
                        c0012b15.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b15.N);
                        break;
                    case 17:
                        C0012b c0012b16 = aVar.f982d;
                        c0012b16.f1007e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0012b16.f1007e);
                        break;
                    case 18:
                        C0012b c0012b17 = aVar.f982d;
                        c0012b17.f1009f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0012b17.f1009f);
                        break;
                    case 19:
                        C0012b c0012b18 = aVar.f982d;
                        c0012b18.f1011g = typedArrayObtainStyledAttributes.getFloat(index2, c0012b18.f1011g);
                        break;
                    case 20:
                        C0012b c0012b19 = aVar.f982d;
                        c0012b19.f1036w = typedArrayObtainStyledAttributes.getFloat(index2, c0012b19.f1036w);
                        break;
                    case 21:
                        C0012b c0012b20 = aVar.f982d;
                        c0012b20.f1005d = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0012b20.f1005d);
                        break;
                    case 22:
                        d dVar = aVar.f980b;
                        dVar.f1056b = typedArrayObtainStyledAttributes.getInt(index2, dVar.f1056b);
                        d dVar2 = aVar.f980b;
                        dVar2.f1056b = f973d[dVar2.f1056b];
                        break;
                    case 23:
                        C0012b c0012b21 = aVar.f982d;
                        c0012b21.f1003c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0012b21.f1003c);
                        break;
                    case 24:
                        C0012b c0012b22 = aVar.f982d;
                        c0012b22.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b22.F);
                        break;
                    case 25:
                        C0012b c0012b23 = aVar.f982d;
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b23.f1013h);
                        if (resourceId9 == -1) {
                            resourceId9 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b23.f1013h = resourceId9;
                        break;
                    case 26:
                        C0012b c0012b24 = aVar.f982d;
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b24.f1015i);
                        if (resourceId10 == -1) {
                            resourceId10 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b24.f1015i = resourceId10;
                        break;
                    case 27:
                        C0012b c0012b25 = aVar.f982d;
                        c0012b25.E = typedArrayObtainStyledAttributes.getInt(index2, c0012b25.E);
                        break;
                    case 28:
                        C0012b c0012b26 = aVar.f982d;
                        c0012b26.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b26.G);
                        break;
                    case 29:
                        C0012b c0012b27 = aVar.f982d;
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b27.f1017j);
                        if (resourceId11 == -1) {
                            resourceId11 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b27.f1017j = resourceId11;
                        break;
                    case 30:
                        C0012b c0012b28 = aVar.f982d;
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b28.f1019k);
                        if (resourceId12 == -1) {
                            resourceId12 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b28.f1019k = resourceId12;
                        break;
                    case 31:
                        C0012b c0012b29 = aVar.f982d;
                        c0012b29.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b29.K);
                        break;
                    case FileHelper.FILESYSTEM_FIND_KEEP_ARRAY /* 32 */:
                        C0012b c0012b30 = aVar.f982d;
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b30.f1032s);
                        if (resourceId13 == -1) {
                            resourceId13 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b30.f1032s = resourceId13;
                        break;
                    case 33:
                        C0012b c0012b31 = aVar.f982d;
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b31.f1033t);
                        if (resourceId14 == -1) {
                            resourceId14 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b31.f1033t = resourceId14;
                        break;
                    case 34:
                        C0012b c0012b32 = aVar.f982d;
                        c0012b32.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b32.H);
                        break;
                    case 35:
                        C0012b c0012b33 = aVar.f982d;
                        int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b33.f1023m);
                        if (resourceId15 == -1) {
                            resourceId15 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b33.f1023m = resourceId15;
                        break;
                    case 36:
                        C0012b c0012b34 = aVar.f982d;
                        int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b34.f1021l);
                        if (resourceId16 == -1) {
                            resourceId16 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b34.f1021l = resourceId16;
                        break;
                    case 37:
                        C0012b c0012b35 = aVar.f982d;
                        c0012b35.f1037x = typedArrayObtainStyledAttributes.getFloat(index2, c0012b35.f1037x);
                        break;
                    case 38:
                        aVar.f979a = typedArrayObtainStyledAttributes.getResourceId(index2, aVar.f979a);
                        break;
                    case 39:
                        C0012b c0012b36 = aVar.f982d;
                        c0012b36.U = typedArrayObtainStyledAttributes.getFloat(index2, c0012b36.U);
                        break;
                    case 40:
                        C0012b c0012b37 = aVar.f982d;
                        c0012b37.T = typedArrayObtainStyledAttributes.getFloat(index2, c0012b37.T);
                        break;
                    case 41:
                        C0012b c0012b38 = aVar.f982d;
                        c0012b38.V = typedArrayObtainStyledAttributes.getInt(index2, c0012b38.V);
                        break;
                    case 42:
                        C0012b c0012b39 = aVar.f982d;
                        c0012b39.W = typedArrayObtainStyledAttributes.getInt(index2, c0012b39.W);
                        break;
                    case 43:
                        d dVar3 = aVar.f980b;
                        dVar3.f1058d = typedArrayObtainStyledAttributes.getFloat(index2, dVar3.f1058d);
                        break;
                    case 44:
                        e eVar = aVar.f983e;
                        eVar.f1073m = true;
                        eVar.f1074n = typedArrayObtainStyledAttributes.getDimension(index2, eVar.f1074n);
                        break;
                    case 45:
                        e eVar2 = aVar.f983e;
                        eVar2.f1063c = typedArrayObtainStyledAttributes.getFloat(index2, eVar2.f1063c);
                        break;
                    case 46:
                        e eVar3 = aVar.f983e;
                        eVar3.f1064d = typedArrayObtainStyledAttributes.getFloat(index2, eVar3.f1064d);
                        break;
                    case 47:
                        e eVar4 = aVar.f983e;
                        eVar4.f1065e = typedArrayObtainStyledAttributes.getFloat(index2, eVar4.f1065e);
                        break;
                    case 48:
                        e eVar5 = aVar.f983e;
                        eVar5.f1066f = typedArrayObtainStyledAttributes.getFloat(index2, eVar5.f1066f);
                        break;
                    case 49:
                        e eVar6 = aVar.f983e;
                        eVar6.f1067g = typedArrayObtainStyledAttributes.getDimension(index2, eVar6.f1067g);
                        break;
                    case 50:
                        e eVar7 = aVar.f983e;
                        eVar7.f1068h = typedArrayObtainStyledAttributes.getDimension(index2, eVar7.f1068h);
                        break;
                    case 51:
                        e eVar8 = aVar.f983e;
                        eVar8.f1070j = typedArrayObtainStyledAttributes.getDimension(index2, eVar8.f1070j);
                        break;
                    case 52:
                        e eVar9 = aVar.f983e;
                        eVar9.f1071k = typedArrayObtainStyledAttributes.getDimension(index2, eVar9.f1071k);
                        break;
                    case 53:
                        e eVar10 = aVar.f983e;
                        eVar10.f1072l = typedArrayObtainStyledAttributes.getDimension(index2, eVar10.f1072l);
                        break;
                    case 54:
                        C0012b c0012b40 = aVar.f982d;
                        c0012b40.X = typedArrayObtainStyledAttributes.getInt(index2, c0012b40.X);
                        break;
                    case 55:
                        C0012b c0012b41 = aVar.f982d;
                        c0012b41.Y = typedArrayObtainStyledAttributes.getInt(index2, c0012b41.Y);
                        break;
                    case 56:
                        C0012b c0012b42 = aVar.f982d;
                        c0012b42.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b42.Z);
                        break;
                    case 57:
                        C0012b c0012b43 = aVar.f982d;
                        c0012b43.f1000a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b43.f1000a0);
                        break;
                    case 58:
                        C0012b c0012b44 = aVar.f982d;
                        c0012b44.f1002b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b44.f1002b0);
                        break;
                    case 59:
                        C0012b c0012b45 = aVar.f982d;
                        c0012b45.f1004c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b45.f1004c0);
                        break;
                    case 60:
                        e eVar11 = aVar.f983e;
                        eVar11.f1062b = typedArrayObtainStyledAttributes.getFloat(index2, eVar11.f1062b);
                        break;
                    case 61:
                        C0012b c0012b46 = aVar.f982d;
                        int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b46.f1039z);
                        if (resourceId17 == -1) {
                            resourceId17 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b46.f1039z = resourceId17;
                        break;
                    case 62:
                        C0012b c0012b47 = aVar.f982d;
                        c0012b47.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b47.A);
                        break;
                    case 63:
                        C0012b c0012b48 = aVar.f982d;
                        c0012b48.B = typedArrayObtainStyledAttributes.getFloat(index2, c0012b48.B);
                        break;
                    case 64:
                        c cVar3 = aVar.f981c;
                        int resourceId18 = typedArrayObtainStyledAttributes.getResourceId(index2, cVar3.f1042b);
                        if (resourceId18 == -1) {
                            resourceId18 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        cVar3.f1042b = resourceId18;
                        break;
                    case 65:
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            aVar.f981c.f1044d = typedArrayObtainStyledAttributes.getString(index2);
                        } else {
                            aVar.f981c.f1044d = q.a.f4593c[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                        }
                        break;
                    case 66:
                        aVar.f981c.f1046f = typedArrayObtainStyledAttributes.getInt(index2, 0);
                        break;
                    case 67:
                        c cVar4 = aVar.f981c;
                        cVar4.f1049i = typedArrayObtainStyledAttributes.getFloat(index2, cVar4.f1049i);
                        break;
                    case 68:
                        d dVar4 = aVar.f980b;
                        dVar4.f1059e = typedArrayObtainStyledAttributes.getFloat(index2, dVar4.f1059e);
                        break;
                    case 69:
                        aVar.f982d.f1006d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        aVar.f982d.f1008e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        C0012b c0012b49 = aVar.f982d;
                        c0012b49.f1010f0 = typedArrayObtainStyledAttributes.getInt(index2, c0012b49.f1010f0);
                        break;
                    case 73:
                        C0012b c0012b50 = aVar.f982d;
                        c0012b50.f1012g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b50.f1012g0);
                        break;
                    case 74:
                        aVar.f982d.f1018j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        C0012b c0012b51 = aVar.f982d;
                        c0012b51.f1026n0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0012b51.f1026n0);
                        break;
                    case 76:
                        c cVar5 = aVar.f981c;
                        cVar5.f1045e = typedArrayObtainStyledAttributes.getInt(index2, cVar5.f1045e);
                        break;
                    case 77:
                        aVar.f982d.f1020k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        d dVar5 = aVar.f980b;
                        dVar5.f1057c = typedArrayObtainStyledAttributes.getInt(index2, dVar5.f1057c);
                        break;
                    case 79:
                        c cVar6 = aVar.f981c;
                        cVar6.f1047g = typedArrayObtainStyledAttributes.getFloat(index2, cVar6.f1047g);
                        break;
                    case 80:
                        C0012b c0012b52 = aVar.f982d;
                        c0012b52.f1022l0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0012b52.f1022l0);
                        break;
                    case 81:
                        C0012b c0012b53 = aVar.f982d;
                        c0012b53.f1024m0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0012b53.f1024m0);
                        break;
                    case 82:
                        c cVar7 = aVar.f981c;
                        cVar7.f1043c = typedArrayObtainStyledAttributes.getInteger(index2, cVar7.f1043c);
                        break;
                    case 83:
                        e eVar12 = aVar.f983e;
                        int resourceId19 = typedArrayObtainStyledAttributes.getResourceId(index2, eVar12.f1069i);
                        if (resourceId19 == -1) {
                            resourceId19 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        eVar12.f1069i = resourceId19;
                        break;
                    case 84:
                        c cVar8 = aVar.f981c;
                        cVar8.f1051k = typedArrayObtainStyledAttributes.getInteger(index2, cVar8.f1051k);
                        break;
                    case 85:
                        c cVar9 = aVar.f981c;
                        cVar9.f1050j = typedArrayObtainStyledAttributes.getFloat(index2, cVar9.f1050j);
                        break;
                    case 86:
                        int i10 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i10 == 1) {
                            aVar.f981c.f1054n = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            c cVar10 = aVar.f981c;
                            if (cVar10.f1054n != -1) {
                                cVar10.f1053m = -2;
                            }
                        } else if (i10 == 3) {
                            aVar.f981c.f1052l = typedArrayObtainStyledAttributes.getString(index2);
                            if (aVar.f981c.f1052l.indexOf("/") > 0) {
                                aVar.f981c.f1054n = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                                aVar.f981c.f1053m = -2;
                            } else {
                                aVar.f981c.f1053m = -1;
                            }
                        } else {
                            c cVar11 = aVar.f981c;
                            cVar11.f1053m = typedArrayObtainStyledAttributes.getInteger(index2, cVar11.f1054n);
                        }
                        break;
                    case 87:
                        StringBuilder sbA3 = android.support.v4.media.b.a("unused attribute 0x");
                        sbA3.append(Integer.toHexString(index2));
                        sbA3.append("   ");
                        sbA3.append(f974e.get(index2));
                        Log.w("ConstraintSet", sbA3.toString());
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sbA4 = android.support.v4.media.b.a("Unknown attribute 0x");
                        sbA4.append(Integer.toHexString(index2));
                        sbA4.append("   ");
                        sbA4.append(f974e.get(index2));
                        Log.w("ConstraintSet", sbA4.toString());
                        break;
                    case 91:
                        C0012b c0012b54 = aVar.f982d;
                        int resourceId20 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b54.f1030q);
                        if (resourceId20 == -1) {
                            resourceId20 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b54.f1030q = resourceId20;
                        break;
                    case 92:
                        C0012b c0012b55 = aVar.f982d;
                        int resourceId21 = typedArrayObtainStyledAttributes.getResourceId(index2, c0012b55.f1031r);
                        if (resourceId21 == -1) {
                            resourceId21 = typedArrayObtainStyledAttributes.getInt(index2, -1);
                        }
                        c0012b55.f1031r = resourceId21;
                        break;
                    case 93:
                        C0012b c0012b56 = aVar.f982d;
                        c0012b56.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b56.L);
                        break;
                    case 94:
                        C0012b c0012b57 = aVar.f982d;
                        c0012b57.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0012b57.S);
                        break;
                    case 95:
                        g(aVar.f982d, typedArrayObtainStyledAttributes, index2, 0);
                        break;
                    case 96:
                        g(aVar.f982d, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        C0012b c0012b58 = aVar.f982d;
                        c0012b58.f1028o0 = typedArrayObtainStyledAttributes.getInt(index2, c0012b58.f1028o0);
                        break;
                }
            }
            C0012b c0012b59 = aVar.f982d;
            if (c0012b59.f1018j0 != null) {
                c0012b59.f1016i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public void f(Context context, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarE = e(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarE.f982d.f999a = true;
                    }
                    this.f978c.put(Integer.valueOf(aVarE.f979a), aVarE);
                }
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }
}
