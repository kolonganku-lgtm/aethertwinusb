package j0;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import xyz.aethersx2.android.FileHelper;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeInfo f4163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4164b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4165c = -1;

    public static class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f4166e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f4167f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f4168g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f4169h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f4170i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f4171j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f4172k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f4173l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f4174m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f4175n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f4176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class<? extends d.a> f4178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d f4179d;

        static {
            new a(4, null);
            new a(8, null);
            f4168g = new a(16, null);
            new a(32, null);
            new a(64, null);
            new a(128, null);
            new a(256, null, d.b.class);
            new a(512, null, d.b.class);
            new a(1024, null, d.c.class);
            new a(2048, null, d.c.class);
            f4169h = new a(4096, null);
            f4170i = new a(8192, null);
            new a(16384, null);
            new a(32768, null);
            new a(65536, null);
            new a(131072, null, d.g.class);
            f4171j = new a(262144, null);
            f4172k = new a(524288, null);
            f4173l = new a(1048576, null);
            new a(2097152, null, d.h.class);
            int i3 = Build.VERSION.SDK_INT;
            new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, d.e.class);
            f4174m = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f4175n = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            new a(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            new a(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            new a(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            new a(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, d.f.class);
            new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, d.C0059d.class);
            new a(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            new a(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            new a(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            new a(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        }

        public a(int i3, CharSequence charSequence) {
            this(null, i3, null, null, null);
        }

        public int a() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f4176a).getId();
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f4176a;
            if (obj2 == null) {
                return aVar.f4176a == null;
            }
            return obj2.equals(aVar.f4176a);
        }

        public int hashCode() {
            Object obj = this.f4176a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public a(int i3, CharSequence charSequence, Class<? extends d.a> cls) {
            this(null, i3, null, null, cls);
        }

        public a(Object obj, int i3, CharSequence charSequence, d dVar, Class<? extends d.a> cls) {
            this.f4177b = i3;
            this.f4179d = dVar;
            if (obj == null) {
                this.f4176a = new AccessibilityNodeInfo.AccessibilityAction(i3, charSequence);
            } else {
                this.f4176a = obj;
            }
            this.f4178c = cls;
        }
    }

    /* JADX INFO: renamed from: j0.b$b, reason: collision with other inner class name */
    public static class C0057b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f4180a;

        public C0057b(Object obj) {
            this.f4180a = obj;
        }

        public static C0057b a(int i3, int i4, boolean z3, int i5) {
            return new C0057b(AccessibilityNodeInfo.CollectionInfo.obtain(i3, i4, z3, i5));
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f4181a;

        public c(Object obj) {
            this.f4181a = obj;
        }

        public static c a(int i3, int i4, int i5, int i6, boolean z3, boolean z4) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, i4, i5, i6, z3, z4));
        }
    }

    public b(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f4163a = accessibilityNodeInfo;
    }

    public static String c(int i3) {
        if (i3 == 1) {
            return "ACTION_FOCUS";
        }
        if (i3 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i3) {
            case 4:
                return "ACTION_SELECT";
            case FileHelper.FILESYSTEM_FIND_FOLDERS /* 8 */:
                return "ACTION_CLEAR_SELECTION";
            case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                return "ACTION_CLICK";
            case FileHelper.FILESYSTEM_FIND_KEEP_ARRAY /* 32 */:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionImeEnter:
                return "ACTION_IME_ENTER";
            default:
                switch (i3) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i3) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    public static ClickableSpan[] f(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public void a(a aVar) {
        this.f4163a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4176a);
    }

    public final List<Integer> b(String str) {
        ArrayList<Integer> integerArrayList = this.f4163a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f4163a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public int d() {
        return this.f4163a.getActions();
    }

    public CharSequence e() {
        return this.f4163a.getClassName();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4163a;
        if (accessibilityNodeInfo == null) {
            if (bVar.f4163a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(bVar.f4163a)) {
            return false;
        }
        return this.f4165c == bVar.f4165c && this.f4164b == bVar.f4164b;
    }

    public CharSequence g() {
        return this.f4163a.getContentDescription();
    }

    public Bundle h() {
        return this.f4163a.getExtras();
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f4163a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public CharSequence i() {
        if (!(!b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty())) {
            return this.f4163a.getText();
        }
        List<Integer> listB = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listB2 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listB3 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listB4 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f4163a.getText(), 0, this.f4163a.getText().length()));
        for (int i3 = 0; i3 < listB.size(); i3++) {
            spannableString.setSpan(new j0.a(listB4.get(i3).intValue(), this, h().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listB.get(i3).intValue(), listB2.get(i3).intValue(), listB3.get(i3).intValue());
        }
        return spannableString;
    }

    public boolean j() {
        return this.f4163a.isEnabled();
    }

    public boolean k(a aVar) {
        return this.f4163a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f4176a);
    }

    public final void l(int i3, boolean z3) {
        Bundle bundleH = h();
        if (bundleH != null) {
            int i4 = bundleH.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i3);
            if (!z3) {
                i3 = 0;
            }
            bundleH.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i3 | i4);
        }
    }

    public void m(Object obj) {
        this.f4163a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C0057b) obj).f4180a);
    }

    public void n(Object obj) {
        this.f4163a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f4181a);
    }

    public void o(View view) {
        this.f4164b = -1;
        this.f4163a.setParent(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public String toString() {
        ?? EmptyList;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        this.f4163a.getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        this.f4163a.getBoundsInScreen(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(this.f4163a.getPackageName());
        sb.append("; className: ");
        sb.append(e());
        sb.append("; text: ");
        sb.append(i());
        sb.append("; contentDescription: ");
        sb.append(g());
        sb.append("; viewId: ");
        sb.append(this.f4163a.getViewIdResourceName());
        sb.append("; checkable: ");
        sb.append(this.f4163a.isCheckable());
        sb.append("; checked: ");
        sb.append(this.f4163a.isChecked());
        sb.append("; focusable: ");
        sb.append(this.f4163a.isFocusable());
        sb.append("; focused: ");
        sb.append(this.f4163a.isFocused());
        sb.append("; selected: ");
        sb.append(this.f4163a.isSelected());
        sb.append("; clickable: ");
        sb.append(this.f4163a.isClickable());
        sb.append("; longClickable: ");
        sb.append(this.f4163a.isLongClickable());
        sb.append("; enabled: ");
        sb.append(j());
        sb.append("; password: ");
        sb.append(this.f4163a.isPassword());
        sb.append("; scrollable: " + this.f4163a.isScrollable());
        sb.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f4163a.getActionList();
        if (actionList != null) {
            EmptyList = new ArrayList();
            int size = actionList.size();
            for (int i3 = 0; i3 < size; i3++) {
                EmptyList.add(new a(actionList.get(i3), 0, null, null, null));
            }
        } else {
            EmptyList = Collections.emptyList();
        }
        for (int i4 = 0; i4 < EmptyList.size(); i4++) {
            a aVar = (a) EmptyList.get(i4);
            String strC = c(aVar.a());
            if (strC.equals("ACTION_UNKNOWN") && ((AccessibilityNodeInfo.AccessibilityAction) aVar.f4176a).getLabel() != null) {
                strC = ((AccessibilityNodeInfo.AccessibilityAction) aVar.f4176a).getLabel().toString();
            }
            sb.append(strC);
            if (i4 != EmptyList.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
