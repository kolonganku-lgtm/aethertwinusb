package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@q.b("activity")
public class a extends q<C0015a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f1651b;

    /* JADX INFO: renamed from: androidx.navigation.a$a, reason: collision with other inner class name */
    public static class C0015a extends i {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Intent f1652l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f1653m;

        public C0015a(q<? extends C0015a> qVar) {
            super(qVar);
        }

        @Override // androidx.navigation.i
        public void d(Context context, AttributeSet attributeSet) {
            super.d(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, s.f1752a);
            String string = typedArrayObtainAttributes.getString(4);
            if (string != null) {
                string = string.replace("${applicationId}", context.getPackageName());
            }
            if (this.f1652l == null) {
                this.f1652l = new Intent();
            }
            this.f1652l.setPackage(string);
            String string2 = typedArrayObtainAttributes.getString(0);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                ComponentName componentName = new ComponentName(context, string2);
                if (this.f1652l == null) {
                    this.f1652l = new Intent();
                }
                this.f1652l.setComponent(componentName);
            }
            String string3 = typedArrayObtainAttributes.getString(1);
            if (this.f1652l == null) {
                this.f1652l = new Intent();
            }
            this.f1652l.setAction(string3);
            String string4 = typedArrayObtainAttributes.getString(2);
            if (string4 != null) {
                Uri uri = Uri.parse(string4);
                if (this.f1652l == null) {
                    this.f1652l = new Intent();
                }
                this.f1652l.setData(uri);
            }
            this.f1653m = typedArrayObtainAttributes.getString(3);
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.navigation.i
        public String toString() {
            Intent intent = this.f1652l;
            ComponentName component = intent == null ? null : intent.getComponent();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (component != null) {
                sb.append(" class=");
                sb.append(component.getClassName());
            } else {
                Intent intent2 = this.f1652l;
                String action = intent2 != null ? intent2.getAction() : null;
                if (action != null) {
                    sb.append(" action=");
                    sb.append(action);
                }
            }
            return sb.toString();
        }
    }

    public static final class b implements q.a {
    }

    public a(Context context) {
        this.f1650a = context;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                this.f1651b = (Activity) context;
                return;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
    }

    @Override // androidx.navigation.q
    public i a() {
        return new C0015a(this);
    }

    @Override // androidx.navigation.q
    public i b(i iVar, Bundle bundle, n nVar, q.a aVar) {
        Intent intent;
        int intExtra;
        C0015a c0015a = (C0015a) iVar;
        if (c0015a.f1652l == null) {
            StringBuilder sbA = android.support.v4.media.b.a("Destination ");
            sbA.append(c0015a.f1705f);
            sbA.append(" does not have an Intent set.");
            throw new IllegalStateException(sbA.toString());
        }
        Intent intent2 = new Intent(c0015a.f1652l);
        if (bundle != null) {
            intent2.putExtras(bundle);
            String str = c0015a.f1653m;
            if (!TextUtils.isEmpty(str)) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (!bundle.containsKey(strGroup)) {
                        throw new IllegalArgumentException("Could not find " + strGroup + " in " + bundle + " to fill data pattern " + str);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(bundle.get(strGroup).toString()));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z3 = aVar instanceof b;
        if (z3) {
            Objects.requireNonNull((b) aVar);
            intent2.addFlags(0);
        }
        if (!(this.f1650a instanceof Activity)) {
            intent2.addFlags(268435456);
        }
        if (nVar != null && nVar.f1726a) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.f1651b;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", c0015a.f1705f);
        Resources resources = this.f1650a.getResources();
        if (nVar != null) {
            int i3 = nVar.f1731f;
            int i4 = nVar.f1732g;
            if ((i3 <= 0 || !resources.getResourceTypeName(i3).equals("animator")) && (i4 <= 0 || !resources.getResourceTypeName(i4).equals("animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i3);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i4);
            } else {
                StringBuilder sbA2 = android.support.v4.media.b.a("Activity destinations do not support Animator resource. Ignoring popEnter resource ");
                sbA2.append(resources.getResourceName(i3));
                sbA2.append(" and popExit resource ");
                sbA2.append(resources.getResourceName(i4));
                sbA2.append("when launching ");
                sbA2.append(c0015a);
                Log.w("ActivityNavigator", sbA2.toString());
            }
        }
        if (z3) {
            Objects.requireNonNull((b) aVar);
            this.f1650a.startActivity(intent2);
        } else {
            this.f1650a.startActivity(intent2);
        }
        if (nVar == null || this.f1651b == null) {
            return null;
        }
        int i5 = nVar.f1729d;
        int i6 = nVar.f1730e;
        if ((i5 <= 0 || !resources.getResourceTypeName(i5).equals("animator")) && (i6 <= 0 || !resources.getResourceTypeName(i6).equals("animator"))) {
            if (i5 < 0 && i6 < 0) {
                return null;
            }
            this.f1651b.overridePendingTransition(Math.max(i5, 0), Math.max(i6, 0));
            return null;
        }
        StringBuilder sbA3 = android.support.v4.media.b.a("Activity destinations do not support Animator resource. Ignoring enter resource ");
        sbA3.append(resources.getResourceName(i5));
        sbA3.append(" and exit resource ");
        sbA3.append(resources.getResourceName(i6));
        sbA3.append("when launching ");
        sbA3.append(c0015a);
        Log.w("ActivityNavigator", sbA3.toString());
        return null;
    }

    @Override // androidx.navigation.q
    public boolean e() {
        Activity activity = this.f1651b;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
