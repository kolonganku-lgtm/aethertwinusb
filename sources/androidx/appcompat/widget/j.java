package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f696b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f697c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0 f698a;

    public class a implements r0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f699a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f700b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f701c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f702d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f703e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f704f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        public final boolean a(int[] iArr, int i3) {
            for (int i4 : iArr) {
                if (i4 == i3) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList b(Context context, int i3) {
            int iC = w0.c(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{w0.f849b, w0.f851d, w0.f850c, w0.f853f}, new int[]{w0.b(context, R.attr.colorButtonNormal), b0.a.a(iC, i3), b0.a.a(iC, i3), i3});
        }

        public final LayerDrawable c(r0 r0Var, Context context, int i3) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i3);
            Drawable drawableE = r0Var.e(context, R.drawable.abc_star_black_48dp);
            Drawable drawableE2 = r0Var.e(context, R.drawable.abc_star_half_black_48dp);
            if ((drawableE instanceof BitmapDrawable) && drawableE.getIntrinsicWidth() == dimensionPixelSize && drawableE.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableE;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableE.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableE2 instanceof BitmapDrawable) && drawableE2.getIntrinsicWidth() == dimensionPixelSize && drawableE2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableE2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableE2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableE2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        public ColorStateList d(Context context, int i3) {
            if (i3 == R.drawable.abc_edit_text_material) {
                ThreadLocal<TypedValue> threadLocal = f.a.f3719a;
                return context.getColorStateList(R.color.abc_tint_edittext);
            }
            if (i3 == R.drawable.abc_switch_track_mtrl_alpha) {
                ThreadLocal<TypedValue> threadLocal2 = f.a.f3719a;
                return context.getColorStateList(R.color.abc_tint_switch_track);
            }
            if (i3 == R.drawable.abc_switch_thumb_material) {
                int[][] iArr = new int[3][];
                int[] iArr2 = new int[3];
                ColorStateList colorStateListD = w0.d(context, R.attr.colorSwitchThumbNormal);
                if (colorStateListD == null || !colorStateListD.isStateful()) {
                    iArr[0] = w0.f849b;
                    iArr2[0] = w0.b(context, R.attr.colorSwitchThumbNormal);
                    iArr[1] = w0.f852e;
                    iArr2[1] = w0.c(context, R.attr.colorControlActivated);
                    iArr[2] = w0.f853f;
                    iArr2[2] = w0.c(context, R.attr.colorSwitchThumbNormal);
                } else {
                    iArr[0] = w0.f849b;
                    iArr2[0] = colorStateListD.getColorForState(iArr[0], 0);
                    iArr[1] = w0.f852e;
                    iArr2[1] = w0.c(context, R.attr.colorControlActivated);
                    iArr[2] = w0.f853f;
                    iArr2[2] = colorStateListD.getDefaultColor();
                }
                return new ColorStateList(iArr, iArr2);
            }
            if (i3 == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, w0.c(context, R.attr.colorButtonNormal));
            }
            if (i3 == R.drawable.abc_btn_borderless_material) {
                return b(context, 0);
            }
            if (i3 == R.drawable.abc_btn_colored_material) {
                return b(context, w0.c(context, R.attr.colorAccent));
            }
            if (i3 == R.drawable.abc_spinner_mtrl_am_alpha || i3 == R.drawable.abc_spinner_textfield_background_material) {
                ThreadLocal<TypedValue> threadLocal3 = f.a.f3719a;
                return context.getColorStateList(R.color.abc_tint_spinner);
            }
            if (a(this.f700b, i3)) {
                return w0.d(context, R.attr.colorControlNormal);
            }
            if (a(this.f703e, i3)) {
                ThreadLocal<TypedValue> threadLocal4 = f.a.f3719a;
                return context.getColorStateList(R.color.abc_tint_default);
            }
            if (a(this.f704f, i3)) {
                ThreadLocal<TypedValue> threadLocal5 = f.a.f3719a;
                return context.getColorStateList(R.color.abc_tint_btn_checkable);
            }
            if (i3 != R.drawable.abc_seekbar_thumb_material) {
                return null;
            }
            ThreadLocal<TypedValue> threadLocal6 = f.a.f3719a;
            return context.getColorStateList(R.color.abc_tint_seek_thumb);
        }

        public final void e(Drawable drawable, int i3, PorterDuff.Mode mode) {
            if (f0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f696b;
            }
            drawable.setColorFilter(j.c(i3, mode));
        }
    }

    public static synchronized j a() {
        if (f697c == null) {
            e();
        }
        return f697c;
    }

    public static synchronized PorterDuffColorFilter c(int i3, PorterDuff.Mode mode) {
        return r0.g(i3, mode);
    }

    public static synchronized void e() {
        if (f697c == null) {
            j jVar = new j();
            f697c = jVar;
            jVar.f698a = r0.c();
            r0 r0Var = f697c.f698a;
            a aVar = new a();
            synchronized (r0Var) {
                r0Var.f787g = aVar;
            }
        }
    }

    public static void f(Drawable drawable, z0 z0Var, int[] iArr) {
        PorterDuff.Mode mode = r0.f778h;
        if (f0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z3 = z0Var.f881d;
        if (!z3 && !z0Var.f880c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterG = null;
        ColorStateList colorStateList = z3 ? z0Var.f878a : null;
        PorterDuff.Mode mode2 = z0Var.f880c ? z0Var.f879b : r0.f778h;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterG = r0.g(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterG);
    }

    public synchronized Drawable b(Context context, int i3) {
        return this.f698a.e(context, i3);
    }

    public synchronized ColorStateList d(Context context, int i3) {
        return this.f698a.h(context, i3);
    }
}
