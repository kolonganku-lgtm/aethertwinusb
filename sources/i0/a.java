package i0;

import android.os.Build;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f4032c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f4033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View.AccessibilityDelegate f4034b;

    /* JADX INFO: renamed from: i0.a$a, reason: collision with other inner class name */
    public static final class C0054a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f4035a;

        public C0054a(a aVar) {
            this.f4035a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f4035a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            j0.c cVarB = this.f4035a.b(view);
            if (cVarB != null) {
                return (AccessibilityNodeProvider) cVarB.f4182a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f4035a.c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Object tag;
            Object objValueOf;
            j0.b bVar = new j0.b(accessibilityNodeInfo);
            WeakHashMap<View, r> weakHashMap = o.f4062a;
            int i3 = Build.VERSION.SDK_INT;
            Object stateDescription = null;
            if (i3 >= 28) {
                tag = Boolean.valueOf(view.isScreenReaderFocusable());
            } else {
                tag = view.getTag(R.id.tag_screen_reader_focusable);
                if (!Boolean.class.isInstance(tag)) {
                    tag = null;
                }
            }
            Boolean bool = (Boolean) tag;
            boolean zBooleanValue = bool == null ? false : bool.booleanValue();
            if (i3 >= 28) {
                accessibilityNodeInfo.setScreenReaderFocusable(zBooleanValue);
            } else {
                bVar.l(1, zBooleanValue);
            }
            if (i3 >= 28) {
                objValueOf = Boolean.valueOf(view.isAccessibilityHeading());
            } else {
                Object tag2 = view.getTag(R.id.tag_accessibility_heading);
                objValueOf = Boolean.class.isInstance(tag2) ? tag2 : null;
            }
            Boolean bool2 = (Boolean) objValueOf;
            boolean zBooleanValue2 = bool2 == null ? false : bool2.booleanValue();
            if (i3 >= 28) {
                accessibilityNodeInfo.setHeading(zBooleanValue2);
            } else {
                bVar.l(2, zBooleanValue2);
            }
            CharSequence charSequenceG = o.g(view);
            if (i3 >= 28) {
                accessibilityNodeInfo.setPaneTitle(charSequenceG);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequenceG);
            }
            if (i3 >= 30) {
                stateDescription = view.getStateDescription();
            } else {
                Object tag3 = view.getTag(R.id.tag_state_description);
                if (CharSequence.class.isInstance(tag3)) {
                    stateDescription = tag3;
                }
            }
            CharSequence charSequence = (CharSequence) stateDescription;
            if (i3 >= 30) {
                accessibilityNodeInfo.setStateDescription(charSequence);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
            }
            this.f4035a.d(view, bVar);
            accessibilityNodeInfo.getText();
            List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            for (int i4 = 0; i4 < listEmptyList.size(); i4++) {
                bVar.a((j0.b.a) listEmptyList.get(i4));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f4035a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f4035a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
            return this.f4035a.g(view, i3, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i3) {
            this.f4035a.h(view, i3);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f4035a.i(view, accessibilityEvent);
        }
    }

    public a() {
        this.f4033a = f4032c;
        this.f4034b = new C0054a(this);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f4033a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public j0.c b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f4033a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new j0.c(accessibilityNodeProvider);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f4033a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, j0.b bVar) {
        this.f4033a.onInitializeAccessibilityNodeInfo(view, bVar.f4163a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f4033a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f4033a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i3, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        WeakReference weakReference;
        boolean z3;
        j0.d.a aVarNewInstance;
        Exception e4;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z4 = false;
        int i4 = 0;
        while (true) {
            if (i4 < listEmptyList.size()) {
                j0.b.a aVar = (j0.b.a) listEmptyList.get(i4);
                if (aVar.a() != i3) {
                    i4++;
                } else if (aVar.f4179d != null) {
                    j0.d.a aVar2 = null;
                    Class<? extends j0.d.a> cls = aVar.f4178c;
                    if (cls != null) {
                        try {
                            aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            try {
                                Objects.requireNonNull(aVarNewInstance);
                            } catch (Exception e5) {
                                e4 = e5;
                                Class<? extends j0.d.a> cls2 = aVar.f4178c;
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e4);
                            }
                        } catch (Exception e6) {
                            aVarNewInstance = null;
                            e4 = e6;
                        }
                        aVar2 = aVarNewInstance;
                    }
                    zPerformAccessibilityAction = aVar.f4179d.a(view, aVar2);
                    break;
                }
            }
            zPerformAccessibilityAction = false;
            break;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f4033a.performAccessibilityAction(view, i3, bundle);
        }
        if (zPerformAccessibilityAction || i3 != R.id.accessibility_action_clickable_span) {
            return zPerformAccessibilityAction;
        }
        int i5 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i5)) != null) {
            ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
            if (clickableSpan == null) {
                z3 = false;
                break;
            }
            ClickableSpan[] clickableSpanArrF = j0.b.f(view.createAccessibilityNodeInfo().getText());
            int i6 = 0;
            while (true) {
                if (clickableSpanArrF == null || i6 >= clickableSpanArrF.length) {
                    z3 = false;
                    break;
                }
                if (clickableSpan.equals(clickableSpanArrF[i6])) {
                    z3 = true;
                    break;
                }
                i6++;
            }
            if (z3) {
                clickableSpan.onClick(view);
                z4 = true;
            }
        }
        return z4;
    }

    public void h(View view, int i3) {
        this.f4033a.sendAccessibilityEvent(view, i3);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f4033a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f4033a = accessibilityDelegate;
        this.f4034b = new C0054a(this);
    }
}
