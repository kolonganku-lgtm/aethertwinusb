package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static r0 f779i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, o.i<ColorStateList>> f781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o.h<String, b> f782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o.i<String> f783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap<Context, o.e<WeakReference<Drawable.ConstantState>>> f784d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f778h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f780j = new a(6);

    public static class a extends o.f<Integer, PorterDuffColorFilter> {
        public a(int i3) {
            super(i3);
        }
    }

    public interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface c {
    }

    public static synchronized r0 c() {
        if (f779i == null) {
            f779i = new r0();
        }
        return f779i;
    }

    public static synchronized PorterDuffColorFilter g(int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        a aVar = f780j;
        Objects.requireNonNull(aVar);
        int i4 = (i3 + 31) * 31;
        porterDuffColorFilterA = aVar.a(Integer.valueOf(mode.hashCode() + i4));
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i3, mode);
            Objects.requireNonNull(aVar);
            aVar.b(Integer.valueOf(mode.hashCode() + i4), porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    public final synchronized boolean a(Context context, long j3, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        o.e<WeakReference<Drawable.ConstantState>> eVar = this.f784d.get(context);
        if (eVar == null) {
            eVar = new o.e<>();
            this.f784d.put(context, eVar);
        }
        eVar.i(j3, new WeakReference<>(constantState));
        return true;
    }

    public final Drawable b(Context context, int i3) {
        if (this.f785e == null) {
            this.f785e = new TypedValue();
        }
        TypedValue typedValue = this.f785e;
        context.getResources().getValue(i3, typedValue, true);
        long j3 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableD = d(context, j3);
        if (drawableD != null) {
            return drawableD;
        }
        c cVar = this.f787g;
        LayerDrawable layerDrawableC = null;
        if (cVar != null) {
            j.a aVar = (j.a) cVar;
            if (i3 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{e(context, R.drawable.abc_cab_background_internal_bg), e(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i3 == R.drawable.abc_ratingbar_material) {
                layerDrawableC = aVar.c(this, context, R.dimen.abc_star_big);
            } else if (i3 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC = aVar.c(this, context, R.dimen.abc_star_medium);
            } else if (i3 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC = aVar.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j3, layerDrawableC);
        }
        return layerDrawableC;
    }

    public final synchronized Drawable d(Context context, long j3) {
        o.e<WeakReference<Drawable.ConstantState>> eVar = this.f784d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceF = eVar.f(j3, null);
        if (weakReferenceF != null) {
            Drawable.ConstantState constantState = weakReferenceF.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            eVar.j(j3);
        }
        return null;
    }

    public synchronized Drawable e(Context context, int i3) {
        return f(context, i3, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r0 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized android.graphics.drawable.Drawable f(android.content.Context r5, int r6, boolean r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f786f     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L6
            goto L2b
        L6:
            r0 = 1
            r4.f786f = r0     // Catch: java.lang.Throwable -> L49
            r1 = 2131230809(0x7f080059, float:1.8077681E38)
            android.graphics.drawable.Drawable r1 = r4.e(r5, r1)     // Catch: java.lang.Throwable -> L49
            r2 = 0
            if (r1 == 0) goto L4b
            boolean r3 = r1 instanceof c1.c     // Catch: java.lang.Throwable -> L49
            if (r3 != 0) goto L29
            java.lang.String r3 = "android.graphics.drawable.VectorDrawable"
            java.lang.Class r1 = r1.getClass()     // Catch: java.lang.Throwable -> L49
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L49
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L28
            goto L29
        L28:
            r0 = r2
        L29:
            if (r0 == 0) goto L4b
        L2b:
            android.graphics.drawable.Drawable r0 = r4.i(r5, r6)     // Catch: java.lang.Throwable -> L49
            if (r0 != 0) goto L35
            android.graphics.drawable.Drawable r0 = r4.b(r5, r6)     // Catch: java.lang.Throwable -> L49
        L35:
            if (r0 != 0) goto L3d
            java.lang.Object r0 = z.a.f5284a     // Catch: java.lang.Throwable -> L49
            android.graphics.drawable.Drawable r0 = r5.getDrawable(r6)     // Catch: java.lang.Throwable -> L49
        L3d:
            if (r0 == 0) goto L43
            android.graphics.drawable.Drawable r0 = r4.j(r5, r6, r7, r0)     // Catch: java.lang.Throwable -> L49
        L43:
            if (r0 == 0) goto L47
            int[] r5 = androidx.appcompat.widget.f0.f654a     // Catch: java.lang.Throwable -> L49
        L47:
            monitor-exit(r4)
            return r0
        L49:
            r5 = move-exception
            goto L55
        L4b:
            r4.f786f = r2     // Catch: java.lang.Throwable -> L49
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = "This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat."
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L49
            throw r5     // Catch: java.lang.Throwable -> L49
        L55:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.r0.f(android.content.Context, int, boolean):android.graphics.drawable.Drawable");
    }

    public synchronized ColorStateList h(Context context, int i3) {
        ColorStateList colorStateListE;
        o.i<ColorStateList> iVar;
        WeakHashMap<Context, o.i<ColorStateList>> weakHashMap = this.f781a;
        ColorStateList colorStateListD = null;
        colorStateListE = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : iVar.e(i3, null);
        if (colorStateListE == null) {
            c cVar = this.f787g;
            if (cVar != null) {
                colorStateListD = ((j.a) cVar).d(context, i3);
            }
            if (colorStateListD != null) {
                if (this.f781a == null) {
                    this.f781a = new WeakHashMap<>();
                }
                o.i<ColorStateList> iVar2 = this.f781a.get(context);
                if (iVar2 == null) {
                    iVar2 = new o.i<>();
                    this.f781a.put(context, iVar2);
                }
                iVar2.a(i3, colorStateListD);
            }
            colorStateListE = colorStateListD;
        }
        return colorStateListE;
    }

    public final Drawable i(Context context, int i3) {
        int next;
        o.h<String, b> hVar = this.f782b;
        if (hVar == null || hVar.isEmpty()) {
            return null;
        }
        o.i<String> iVar = this.f783c;
        if (iVar != null) {
            String strE = iVar.e(i3, null);
            if ("appcompat_skip_skip".equals(strE) || (strE != null && this.f782b.getOrDefault(strE, null) == null)) {
                return null;
            }
        } else {
            this.f783c = new o.i<>();
        }
        if (this.f785e == null) {
            this.f785e = new TypedValue();
        }
        TypedValue typedValue = this.f785e;
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        long j3 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableD = d(context, j3);
        if (drawableD != null) {
            return drawableD;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i3);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f783c.a(i3, name);
                b bVar = this.f782b.get(name);
                if (bVar != null) {
                    drawableD = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableD != null) {
                    drawableD.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, j3, drawableD);
                }
            } catch (Exception e4) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e4);
            }
        }
        if (drawableD == null) {
            this.f783c.a(i3, "appcompat_skip_skip");
        }
        return drawableD;
    }

    public final Drawable j(Context context, int i3, boolean z3, Drawable drawable) {
        ColorStateList colorStateListH = h(context, i3);
        PorterDuff.Mode mode = null;
        if (colorStateListH != null) {
            if (f0.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setTintList(colorStateListH);
            c cVar = this.f787g;
            if (cVar != null) {
                if (i3 == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
            }
            if (mode == null) {
                return drawable;
            }
            drawable.setTintMode(mode);
            return drawable;
        }
        c cVar2 = this.f787g;
        if (cVar2 != null) {
            j.a aVar = (j.a) cVar2;
            boolean z4 = true;
            if (i3 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = w0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = j.f696b;
                aVar.e(drawableFindDrawableByLayerId, iC, mode2);
                aVar.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), w0.c(context, R.attr.colorControlNormal), mode2);
                aVar.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), w0.c(context, R.attr.colorControlActivated), mode2);
            } else if (i3 == R.drawable.abc_ratingbar_material || i3 == R.drawable.abc_ratingbar_indicator_material || i3 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = w0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = j.f696b;
                aVar.e(drawableFindDrawableByLayerId2, iB, mode3);
                aVar.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), w0.c(context, R.attr.colorControlActivated), mode3);
                aVar.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), w0.c(context, R.attr.colorControlActivated), mode3);
            } else {
                z4 = false;
            }
            if (z4) {
                return drawable;
            }
        }
        if (k(context, i3, drawable) || !z3) {
            return drawable;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public boolean k(Context context, int i3, Drawable drawable) {
        int i4;
        boolean z3;
        int iRound;
        boolean z4;
        c cVar = this.f787g;
        if (cVar != null) {
            j.a aVar = (j.a) cVar;
            Objects.requireNonNull(aVar);
            PorterDuff.Mode mode = j.f696b;
            boolean zA = aVar.a(aVar.f699a, i3);
            int i5 = android.R.attr.colorBackground;
            if (zA) {
                i5 = R.attr.colorControlNormal;
            } else if (aVar.a(aVar.f701c, i3)) {
                i5 = R.attr.colorControlActivated;
            } else if (aVar.a(aVar.f702d, i3)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i3 == R.drawable.abc_list_divider_mtrl_alpha) {
                    i4 = android.R.attr.colorForeground;
                    iRound = Math.round(40.8f);
                    z3 = true;
                } else if (i3 != R.drawable.abc_dialog_material_background) {
                    i4 = 0;
                    z3 = false;
                    iRound = -1;
                }
                if (z3) {
                    if (f0.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(j.c(w0.c(context, i4), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    return true;
                }
            }
            i4 = i5;
            iRound = -1;
            z3 = true;
            if (z3) {
                if (f0.a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(j.c(w0.c(context, i4), mode));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                return true;
            }
        }
        return false;
    }
}
