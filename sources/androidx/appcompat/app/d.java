package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.j0;
import androidx.core.widget.NestedScrollView;
import e.m;
import i0.o;
import i0.r;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class d extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AlertController f195f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AlertController.b f196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f197b;

        public a(Context context) {
            int iD = d.d(context, 0);
            this.f196a = new AlertController.b(new ContextThemeWrapper(context, d.d(context, iD)));
            this.f197b = iD;
        }

        public d a() {
            ListAdapter dVar;
            d dVar2 = new d(this.f196a.f163a, this.f197b);
            AlertController.b bVar = this.f196a;
            AlertController alertController = dVar2.f195f;
            View view = bVar.f167e;
            if (view != null) {
                alertController.G = view;
            } else {
                CharSequence charSequence = bVar.f166d;
                if (charSequence != null) {
                    alertController.f138e = charSequence;
                    TextView textView = alertController.E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f165c;
                if (drawable != null) {
                    alertController.C = drawable;
                    alertController.B = 0;
                    ImageView imageView = alertController.D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.D.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar.f168f;
            if (charSequence2 != null) {
                alertController.f139f = charSequence2;
                TextView textView2 = alertController.F;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.f169g;
            if (charSequence3 != null) {
                alertController.e(-1, charSequence3, bVar.f170h, null, null);
            }
            CharSequence charSequence4 = bVar.f171i;
            if (charSequence4 != null) {
                alertController.e(-2, charSequence4, bVar.f172j, null, null);
            }
            CharSequence charSequence5 = bVar.f173k;
            if (charSequence5 != null) {
                alertController.e(-3, charSequence5, bVar.f174l, null, null);
            }
            if (bVar.f178p != null || bVar.f179q != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f164b.inflate(alertController.L, (ViewGroup) null);
                if (bVar.f183u) {
                    dVar = new androidx.appcompat.app.a(bVar, bVar.f163a, alertController.M, R.id.text1, bVar.f178p, recycleListView);
                } else {
                    int i3 = bVar.f184v ? alertController.N : alertController.O;
                    dVar = bVar.f179q;
                    if (dVar == null) {
                        dVar = new AlertController.d(bVar.f163a, i3, R.id.text1, bVar.f178p);
                    }
                }
                alertController.H = dVar;
                alertController.I = bVar.f185w;
                if (bVar.f180r != null) {
                    recycleListView.setOnItemClickListener(new b(bVar, alertController));
                } else if (bVar.f186x != null) {
                    recycleListView.setOnItemClickListener(new c(bVar, recycleListView, alertController));
                }
                if (bVar.f184v) {
                    recycleListView.setChoiceMode(1);
                } else if (bVar.f183u) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.f140g = recycleListView;
            }
            View view2 = bVar.f181s;
            if (view2 != null) {
                alertController.f141h = view2;
                alertController.f142i = 0;
                alertController.f147n = false;
            }
            Objects.requireNonNull(this.f196a);
            dVar2.setCancelable(true);
            Objects.requireNonNull(this.f196a);
            dVar2.setCanceledOnTouchOutside(true);
            dVar2.setOnCancelListener(this.f196a.f175m);
            dVar2.setOnDismissListener(this.f196a.f176n);
            DialogInterface.OnKeyListener onKeyListener = this.f196a.f177o;
            if (onKeyListener != null) {
                dVar2.setOnKeyListener(onKeyListener);
            }
            return dVar2;
        }

        public a b(int i3) {
            AlertController.b bVar = this.f196a;
            bVar.f168f = bVar.f163a.getText(i3);
            return this;
        }

        public a c(int i3, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f196a;
            bVar.f171i = bVar.f163a.getText(i3);
            this.f196a.f172j = onClickListener;
            return this;
        }

        public a d(int i3, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f196a;
            bVar.f173k = bVar.f163a.getText(i3);
            this.f196a.f174l = onClickListener;
            return this;
        }

        public a e(int i3, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f196a;
            bVar.f169g = bVar.f163a.getText(i3);
            this.f196a.f170h = onClickListener;
            return this;
        }

        public a f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f196a;
            bVar.f169g = charSequence;
            bVar.f170h = onClickListener;
            return this;
        }

        public a g(CharSequence[] charSequenceArr, int i3, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f196a;
            bVar.f178p = charSequenceArr;
            bVar.f180r = onClickListener;
            bVar.f185w = i3;
            bVar.f184v = true;
            return this;
        }

        public a h(int i3) {
            AlertController.b bVar = this.f196a;
            bVar.f166d = bVar.f163a.getText(i3);
            return this;
        }
    }

    public d(Context context, int i3) {
        super(context, d(context, i3));
        this.f195f = new AlertController(getContext(), this, getWindow());
    }

    public static int d(Context context, int i3) {
        if (((i3 >>> 24) & 255) >= 1) {
            return i3;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(xyz.aethersx2.custom.R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // e.m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i3;
        View view;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        AlertController alertController = this.f195f;
        alertController.f135b.setContentView(alertController.K == 0 ? alertController.J : alertController.J);
        View viewFindViewById2 = alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(xyz.aethersx2.custom.R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(xyz.aethersx2.custom.R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(xyz.aethersx2.custom.R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(xyz.aethersx2.custom.R.id.customPanel);
        View viewInflate = alertController.f141h;
        if (viewInflate == null) {
            viewInflate = alertController.f142i != 0 ? LayoutInflater.from(alertController.f134a).inflate(alertController.f142i, viewGroup, false) : null;
        }
        boolean z3 = viewInflate != null;
        if (!z3 || !AlertController.a(viewInflate)) {
            alertController.f136c.setFlags(131072, 131072);
        }
        if (z3) {
            FrameLayout frameLayout = (FrameLayout) alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f147n) {
                frameLayout.setPadding(alertController.f143j, alertController.f144k, alertController.f145l, alertController.f146m);
            }
            if (alertController.f140g != null) {
                ((LinearLayout.LayoutParams) ((j0.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(xyz.aethersx2.custom.R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(xyz.aethersx2.custom.R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(xyz.aethersx2.custom.R.id.buttonPanel);
        ViewGroup viewGroupD = alertController.d(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupD2 = alertController.d(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupD3 = alertController.d(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.scrollView);
        alertController.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupD2.findViewById(R.id.message);
        alertController.F = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f139f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.A.removeView(alertController.F);
                if (alertController.f140g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.A.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.A);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.f140g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupD2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupD3.findViewById(R.id.button1);
        alertController.f148o = button;
        button.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.f149p) && alertController.f151r == null) {
            alertController.f148o.setVisibility(8);
            i3 = 0;
        } else {
            alertController.f148o.setText(alertController.f149p);
            Drawable drawable = alertController.f151r;
            if (drawable != null) {
                int i4 = alertController.f137d;
                drawable.setBounds(0, 0, i4, i4);
                alertController.f148o.setCompoundDrawables(alertController.f151r, null, null, null);
            }
            alertController.f148o.setVisibility(0);
            i3 = 1;
        }
        Button button2 = (Button) viewGroupD3.findViewById(R.id.button2);
        alertController.f152s = button2;
        button2.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.f153t) && alertController.f155v == null) {
            alertController.f152s.setVisibility(8);
        } else {
            alertController.f152s.setText(alertController.f153t);
            Drawable drawable2 = alertController.f155v;
            if (drawable2 != null) {
                int i5 = alertController.f137d;
                drawable2.setBounds(0, 0, i5, i5);
                alertController.f152s.setCompoundDrawables(alertController.f155v, null, null, null);
            }
            alertController.f152s.setVisibility(0);
            i3 |= 2;
        }
        Button button3 = (Button) viewGroupD3.findViewById(R.id.button3);
        alertController.f156w = button3;
        button3.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.f157x) && alertController.f159z == null) {
            alertController.f156w.setVisibility(8);
            view = null;
        } else {
            alertController.f156w.setText(alertController.f157x);
            Drawable drawable3 = alertController.f159z;
            if (drawable3 != null) {
                int i6 = alertController.f137d;
                drawable3.setBounds(0, 0, i6, i6);
                view = null;
                alertController.f156w.setCompoundDrawables(alertController.f159z, null, null, null);
            } else {
                view = null;
            }
            alertController.f156w.setVisibility(0);
            i3 |= 4;
        }
        Context context = alertController.f134a;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(xyz.aethersx2.custom.R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i3 == 1) {
                alertController.b(alertController.f148o);
            } else if (i3 == 2) {
                alertController.b(alertController.f152s);
            } else if (i3 == 4) {
                alertController.b(alertController.f156w);
            }
        }
        if (!(i3 != 0)) {
            viewGroupD3.setVisibility(8);
        }
        if (alertController.G != null) {
            viewGroupD.addView(alertController.G, 0, new ViewGroup.LayoutParams(-1, -2));
            alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.title_template).setVisibility(8);
        } else {
            alertController.D = (ImageView) alertController.f136c.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(alertController.f138e)) && alertController.P) {
                TextView textView2 = (TextView) alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.alertTitle);
                alertController.E = textView2;
                textView2.setText(alertController.f138e);
                int i7 = alertController.B;
                if (i7 != 0) {
                    alertController.D.setImageResource(i7);
                } else {
                    Drawable drawable4 = alertController.C;
                    if (drawable4 != null) {
                        alertController.D.setImageDrawable(drawable4);
                    } else {
                        alertController.E.setPadding(alertController.D.getPaddingLeft(), alertController.D.getPaddingTop(), alertController.D.getPaddingRight(), alertController.D.getPaddingBottom());
                        alertController.D.setVisibility(8);
                    }
                }
            } else {
                alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.title_template).setVisibility(8);
                alertController.D.setVisibility(8);
                viewGroupD.setVisibility(8);
            }
        }
        boolean z4 = viewGroup.getVisibility() != 8;
        int i8 = (viewGroupD == null || viewGroupD.getVisibility() == 8) ? 0 : 1;
        boolean z5 = viewGroupD3.getVisibility() != 8;
        if (!z5 && (viewFindViewById = viewGroupD2.findViewById(xyz.aethersx2.custom.R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i8 != 0) {
            NestedScrollView nestedScrollView2 = alertController.A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (alertController.f139f == null && alertController.f140g == null) ? view : viewGroupD.findViewById(xyz.aethersx2.custom.R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupD2.findViewById(xyz.aethersx2.custom.R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        ListView listView = alertController.f140g;
        if (listView instanceof AlertController.RecycleListView) {
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) listView;
            Objects.requireNonNull(recycleListView);
            if (!z5 || i8 == 0) {
                recycleListView.setPadding(recycleListView.getPaddingLeft(), i8 != 0 ? recycleListView.getPaddingTop() : recycleListView.f160d, recycleListView.getPaddingRight(), z5 ? recycleListView.getPaddingBottom() : recycleListView.f161e);
            }
        }
        if (!z4) {
            View view2 = alertController.f140g;
            if (view2 == null) {
                view2 = alertController.A;
            }
            if (view2 != null) {
                int i9 = z5 ? 2 : 0;
                View viewFindViewById11 = alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.scrollIndicatorUp);
                View viewFindViewById12 = alertController.f136c.findViewById(xyz.aethersx2.custom.R.id.scrollIndicatorDown);
                WeakHashMap<View, r> weakHashMap = o.f4062a;
                view2.setScrollIndicators(i8 | i9, 3);
                if (viewFindViewById11 != null) {
                    viewGroupD2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupD2.removeView(viewFindViewById12);
                }
            }
        }
        ListView listView2 = alertController.f140g;
        if (listView2 == null || (listAdapter = alertController.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = alertController.I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f195f.A;
        if (nestedScrollView != null && nestedScrollView.j(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f195f.A;
        if (nestedScrollView != null && nestedScrollView.j(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i3, keyEvent);
    }

    @Override // e.m, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f195f;
        alertController.f138e = charSequence;
        TextView textView = alertController.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
