package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.b1;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements j.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RadioButton f214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CheckBox f216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Context f223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Drawable f225q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f226r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LayoutInflater f227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f228t;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b1 b1VarQ = b1.q(getContext(), attributeSet, d.b.f3298q, R.attr.listMenuViewStyle, 0);
        this.f221m = b1VarQ.g(5);
        this.f222n = b1VarQ.l(1, -1);
        this.f224p = b1VarQ.a(7, false);
        this.f223o = context;
        this.f225q = b1VarQ.g(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f226r = typedArrayObtainStyledAttributes.hasValue(0);
        b1VarQ.f594b.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f227s == null) {
            this.f227s = LayoutInflater.from(getContext());
        }
        return this.f227s;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        ImageView imageView = this.f218j;
        if (imageView != null) {
            imageView.setVisibility(z3 ? 0 : 8);
        }
    }

    public final void a() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f216h = checkBox;
        LinearLayout linearLayout = this.f220l;
        if (linearLayout != null) {
            linearLayout.addView(checkBox, -1);
        } else {
            addView(checkBox, -1);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f219k;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f219k.getLayoutParams();
        rect.top = this.f219k.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    public final void b() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f214f = radioButton;
        LinearLayout linearLayout = this.f220l;
        if (linearLayout != null) {
            linearLayout.addView(radioButton, -1);
        } else {
            addView(radioButton, -1);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void d(g gVar, int i3) {
        String string;
        this.f212d = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.f316e);
        setCheckable(gVar.isCheckable());
        boolean zN = gVar.n();
        gVar.e();
        int i4 = (zN && this.f212d.n()) ? 0 : 8;
        if (i4 == 0) {
            TextView textView = this.f217i;
            g gVar2 = this.f212d;
            char cE = gVar2.e();
            if (cE == 0) {
                string = "";
            } else {
                Resources resources = gVar2.f325n.f285a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(gVar2.f325n.f285a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i5 = gVar2.f325n.n() ? gVar2.f322k : gVar2.f320i;
                g.c(sb, i5, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                g.c(sb, i5, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                g.c(sb, i5, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                g.c(sb, i5, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                g.c(sb, i5, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                g.c(sb, i5, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (cE == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (cE == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (cE != ' ') {
                    sb.append(cE);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f217i.getVisibility() != i4) {
            this.f217i.setVisibility(i4);
        }
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.f328q);
    }

    @Override // androidx.appcompat.view.menu.j.a
    public g getItemData() {
        return this.f212d;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Drawable drawable = this.f221m;
        WeakHashMap<View, r> weakHashMap = o.f4062a;
        setBackground(drawable);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f215g = textView;
        int i3 = this.f222n;
        if (i3 != -1) {
            textView.setTextAppearance(this.f223o, i3);
        }
        this.f217i = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f218j = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f225q);
        }
        this.f219k = (ImageView) findViewById(R.id.group_divider);
        this.f220l = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        if (this.f213e != null && this.f224p) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f213e.getLayoutParams();
            int i5 = layoutParams.height;
            if (i5 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i5;
            }
        }
        super.onMeasure(i3, i4);
    }

    public void setCheckable(boolean z3) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (!z3 && this.f214f == null && this.f216h == null) {
            return;
        }
        if (this.f212d.h()) {
            if (this.f214f == null) {
                b();
            }
            compoundButton = this.f214f;
            compoundButton2 = this.f216h;
        } else {
            if (this.f216h == null) {
                a();
            }
            compoundButton = this.f216h;
            compoundButton2 = this.f214f;
        }
        if (z3) {
            compoundButton.setChecked(this.f212d.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f216h;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f214f;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if (this.f212d.h()) {
            if (this.f214f == null) {
                b();
            }
            compoundButton = this.f214f;
        } else {
            if (this.f216h == null) {
                a();
            }
            compoundButton = this.f216h;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f228t = z3;
        this.f224p = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        ImageView imageView = this.f219k;
        if (imageView != null) {
            imageView.setVisibility((this.f226r || !z3) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        Objects.requireNonNull(this.f212d.f325n);
        boolean z3 = this.f228t;
        if (z3 || this.f224p) {
            ImageView imageView = this.f213e;
            if (imageView == null && drawable == null && !this.f224p) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f213e = imageView2;
                LinearLayout linearLayout = this.f220l;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f224p) {
                this.f213e.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f213e;
            if (!z3) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f213e.getVisibility() != 0) {
                this.f213e.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f215g.getVisibility() != 8) {
                this.f215g.setVisibility(8);
            }
        } else {
            this.f215g.setText(charSequence);
            if (this.f215g.getVisibility() != 0) {
                this.f215g.setVisibility(0);
            }
        }
    }
}
