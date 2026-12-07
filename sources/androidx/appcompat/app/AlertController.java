package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import e.m;
import java.lang.ref.WeakReference;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class AlertController {
    public NestedScrollView A;
    public Drawable C;
    public ImageView D;
    public TextView E;
    public TextView F;
    public View G;
    public ListAdapter H;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public Handler Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ListView f140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f146m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CharSequence f153t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f154u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f155v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Button f156w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f157x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Message f158y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Drawable f159z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f147n = false;
    public int B = 0;
    public int I = -1;
    public final View.OnClickListener R = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f161e;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.b.f3300s);
            this.f161e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f160d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f148o && (message3 = alertController.f150q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f152s || (message2 = alertController.f154u) == null) {
                messageObtain = (view != alertController.f156w || (message = alertController.f158y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.Q.obtainMessage(1, alertController2.f135b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Drawable f165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f167e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f168f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f169g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public DialogInterface.OnClickListener f170h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f171i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public DialogInterface.OnClickListener f172j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f173k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public DialogInterface.OnClickListener f174l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public DialogInterface.OnCancelListener f175m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnDismissListener f176n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public DialogInterface.OnKeyListener f177o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public CharSequence[] f178p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public ListAdapter f179q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public DialogInterface.OnClickListener f180r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public View f181s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean[] f182t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f183u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f184v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f185w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f186x;

        public b(Context context) {
            this.f163a = context;
            this.f164b = (LayoutInflater) context.getSystemService("layout_inflater");
        }
    }

    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<DialogInterface> f187a;

        public c(DialogInterface dialogInterface) {
            this.f187a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == -3 || i3 == -2 || i3 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f187a.get(), message.what);
            } else {
                if (i3 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i3, int i4, CharSequence[] charSequenceArr) {
            super(context, i3, i4, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, m mVar, Window window) {
        this.f134a = context;
        this.f135b = mVar;
        this.f136c = window;
        this.Q = new c(mVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, d.b.f3286e, R.attr.alertDialogStyle, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f137d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        mVar.a().u(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void c(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public final void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public final ViewGroup d(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public void e(int i3, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        Message messageObtainMessage = onClickListener != null ? this.Q.obtainMessage(i3, onClickListener) : null;
        if (i3 == -3) {
            this.f157x = charSequence;
            this.f158y = messageObtainMessage;
            this.f159z = null;
        } else if (i3 == -2) {
            this.f153t = charSequence;
            this.f154u = messageObtainMessage;
            this.f155v = null;
        } else {
            if (i3 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f149p = charSequence;
            this.f150q = messageObtainMessage;
            this.f151r = null;
        }
    }
}
