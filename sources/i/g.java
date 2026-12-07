package i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.b1;
import androidx.appcompat.widget.f0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f3987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f3988f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f3989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f3991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3992d;

    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Class<?>[] f3993f = {MenuItem.class};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f3994d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Method f3995e;

        public a(Object obj, String str) {
            this.f3994d = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f3995e = cls.getMethod(str, f3993f);
            } catch (Exception e4) {
                StringBuilder sbA = androidx.activity.result.d.a("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbA.append(cls.getName());
                InflateException inflateException = new InflateException(sbA.toString());
                inflateException.initCause(e4);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f3995e.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f3995e.invoke(this.f3994d, menuItem)).booleanValue();
                }
                this.f3995e.invoke(this.f3994d, menuItem);
                return true;
            } catch (Exception e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    public class b {
        public CharSequence A;
        public CharSequence B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Menu f3996a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4003h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4004i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f4005j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f4006k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f4007l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f4008m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f4009n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f4010o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f4011p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f4012q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f4013r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f4014s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f4015t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f4016u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f4017v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f4018w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f4019x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f4020y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public i0.b f4021z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3997b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3998c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3999d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4000e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4001f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4002g = true;

        public b(Menu menu) {
            this.f3996a = menu;
        }

        public SubMenu a() {
            this.f4003h = true;
            SubMenu subMenuAddSubMenu = this.f3996a.addSubMenu(this.f3997b, this.f4004i, this.f4005j, this.f4006k);
            c(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public final <T> T b(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f3991c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e4) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e4);
                return null;
            }
        }

        public final void c(MenuItem menuItem) {
            boolean z3 = false;
            menuItem.setChecked(this.f4014s).setVisible(this.f4015t).setEnabled(this.f4016u).setCheckable(this.f4013r >= 1).setTitleCondensed(this.f4007l).setIcon(this.f4008m);
            int i3 = this.f4017v;
            if (i3 >= 0) {
                menuItem.setShowAsAction(i3);
            }
            if (this.f4020y != null) {
                if (g.this.f3991c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                g gVar = g.this;
                if (gVar.f3992d == null) {
                    gVar.f3992d = gVar.a(gVar.f3991c);
                }
                menuItem.setOnMenuItemClickListener(new a(gVar.f3992d, this.f4020y));
            }
            if (this.f4013r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).k(true);
                } else if (menuItem instanceof j.c) {
                    j.c cVar = (j.c) menuItem;
                    try {
                        if (cVar.f4148e == null) {
                            cVar.f4148e = cVar.f4147d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f4148e.invoke(cVar.f4147d, Boolean.TRUE);
                    } catch (Exception e4) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e4);
                    }
                }
            }
            String str = this.f4019x;
            if (str != null) {
                menuItem.setActionView((View) b(str, g.f3987e, g.this.f3989a));
                z3 = true;
            }
            int i4 = this.f4018w;
            if (i4 > 0) {
                if (z3) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i4);
                }
            }
            i0.b bVar = this.f4021z;
            if (bVar != null) {
                if (menuItem instanceof d0.b) {
                    ((d0.b) menuItem).b(bVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.A;
            boolean z4 = menuItem instanceof d0.b;
            if (z4) {
                ((d0.b) menuItem).setContentDescription(charSequence);
            } else {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.B;
            if (z4) {
                ((d0.b) menuItem).setTooltipText(charSequence2);
            } else {
                menuItem.setTooltipText(charSequence2);
            }
            char c4 = this.f4009n;
            int i5 = this.f4010o;
            if (z4) {
                ((d0.b) menuItem).setAlphabeticShortcut(c4, i5);
            } else {
                menuItem.setAlphabeticShortcut(c4, i5);
            }
            char c5 = this.f4011p;
            int i6 = this.f4012q;
            if (z4) {
                ((d0.b) menuItem).setNumericShortcut(c5, i6);
            } else {
                menuItem.setNumericShortcut(c5, i6);
            }
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                if (z4) {
                    ((d0.b) menuItem).setIconTintMode(mode);
                } else {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.C;
            if (colorStateList != null) {
                if (z4) {
                    ((d0.b) menuItem).setIconTintList(colorStateList);
                } else {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f3987e = clsArr;
        f3988f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f3991c = context;
        Object[] objArr = {context};
        this.f3989a = objArr;
        this.f3990b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e4 A[PHI: r9
      0x00e4: PHI (r9v2 boolean) = 
      (r9v6 boolean)
      (r9v7 boolean)
      (r9v8 boolean)
      (r9v9 boolean)
      (r9v10 boolean)
      (r9v4 boolean)
      (r9v11 boolean)
      (r9v12 boolean)
      (r9v13 boolean)
      (r9v14 boolean)
     binds: [B:40:0x00a4, B:81:0x0210, B:44:0x00b3, B:17:0x0045, B:38:0x00a0, B:39:0x00a2, B:30:0x0078, B:36:0x0088, B:35:0x0084, B:26:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ColorStateList colorStateList;
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException(f.a("Expecting menu, got ", name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z3 = false;
        boolean z4 = false;
        while (!z3) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType != 3) {
                    z3 = z3;
                    z3 = z3;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (z4 && name2.equals(str)) {
                        str = null;
                        z4 = false;
                    } else {
                        if (name2.equals("group")) {
                            bVar.f3997b = 0;
                            bVar.f3998c = 0;
                            bVar.f3999d = 0;
                            bVar.f4000e = 0;
                            bVar.f4001f = true;
                            bVar.f4002g = true;
                            z3 = z3;
                        } else if (name2.equals("item")) {
                            if (!bVar.f4003h) {
                                i0.b bVar2 = bVar.f4021z;
                                if (bVar2 == null || !bVar2.a()) {
                                    z3 = z3;
                                    z3 = z3;
                                    bVar.f4003h = true;
                                    bVar.c(bVar.f3996a.add(bVar.f3997b, bVar.f4004i, bVar.f4005j, bVar.f4006k));
                                    z3 = z3;
                                } else {
                                    z3 = z3;
                                    bVar.a();
                                    z3 = z3;
                                }
                            }
                        } else if (name2.equals("menu")) {
                            z3 = z3;
                            z3 = true;
                        }
                        z3 = z3;
                        z3 = z3;
                    }
                }
            } else if (z4) {
                z3 = z3;
                z3 = z3;
            } else {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    TypedArray typedArrayObtainStyledAttributes = g.this.f3991c.obtainStyledAttributes(attributeSet, d.b.f3296o);
                    bVar.f3997b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    bVar.f3998c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    bVar.f3999d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    bVar.f4000e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    bVar.f4001f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    bVar.f4002g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                    z3 = z3;
                } else if (name3.equals("item")) {
                    b1 b1VarP = b1.p(g.this.f3991c, attributeSet, d.b.f3297p);
                    bVar.f4004i = b1VarP.l(2, 0);
                    bVar.f4005j = (b1VarP.j(5, bVar.f3998c) & (-65536)) | (b1VarP.j(6, bVar.f3999d) & 65535);
                    bVar.f4006k = b1VarP.n(7);
                    bVar.f4007l = b1VarP.n(8);
                    bVar.f4008m = b1VarP.l(0, 0);
                    String strM = b1VarP.m(9);
                    bVar.f4009n = strM == null ? (char) 0 : strM.charAt(0);
                    bVar.f4010o = b1VarP.j(16, 4096);
                    String strM2 = b1VarP.m(10);
                    bVar.f4011p = strM2 == null ? (char) 0 : strM2.charAt(0);
                    bVar.f4012q = b1VarP.j(20, 4096);
                    if (b1VarP.o(11)) {
                        bVar.f4013r = b1VarP.a(11, false) ? 1 : 0;
                    } else {
                        bVar.f4013r = bVar.f4000e;
                    }
                    bVar.f4014s = b1VarP.a(3, false);
                    bVar.f4015t = b1VarP.a(4, bVar.f4001f);
                    bVar.f4016u = b1VarP.a(1, bVar.f4002g);
                    bVar.f4017v = b1VarP.j(21, -1);
                    bVar.f4020y = b1VarP.m(12);
                    bVar.f4018w = b1VarP.l(13, 0);
                    bVar.f4019x = b1VarP.m(15);
                    String strM3 = b1VarP.m(14);
                    boolean z5 = strM3 != null;
                    if (z5 && bVar.f4018w == 0 && bVar.f4019x == null) {
                        bVar.f4021z = (i0.b) bVar.b(strM3, f3988f, g.this.f3990b);
                    } else {
                        if (z5) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar.f4021z = null;
                    }
                    bVar.A = b1VarP.n(17);
                    bVar.B = b1VarP.n(22);
                    if (b1VarP.o(19)) {
                        bVar.D = f0.c(b1VarP.j(19, -1), bVar.D);
                        colorStateList = null;
                    } else {
                        colorStateList = null;
                        bVar.D = null;
                    }
                    if (b1VarP.o(18)) {
                        bVar.C = b1VarP.c(18);
                    } else {
                        bVar.C = colorStateList;
                    }
                    b1VarP.f594b.recycle();
                    bVar.f4003h = false;
                    z3 = z3;
                } else if (name3.equals("menu")) {
                    b(xmlPullParser, attributeSet, bVar.a());
                } else {
                    str = name3;
                    z4 = true;
                }
                z3 = z3;
                z3 = z3;
            }
            eventType = xmlPullParser.next();
            z3 = z3;
            z4 = z4;
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i3, Menu menu) {
        if (!(menu instanceof d0.a)) {
            super.inflate(i3, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f3991c.getResources().getLayout(i3);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e4) {
                    throw new InflateException("Error inflating menu XML", e4);
                }
            } catch (IOException e5) {
                throw new InflateException("Error inflating menu XML", e5);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
