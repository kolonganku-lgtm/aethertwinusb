package androidx.navigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f1723c = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f1725b;

    public m(Context context, r rVar) {
        this.f1724a = context;
        this.f1725b = rVar;
    }

    public static o a(TypedValue typedValue, o oVar, o oVar2, String str, String str2) throws XmlPullParserException {
        if (oVar == null || oVar == oVar2) {
            return oVar != null ? oVar : oVar2;
        }
        throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
    }

    public final i b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i3) throws XmlPullParserException {
        int i4;
        int depth;
        int i5;
        String strReplace;
        i iVarA = this.f1725b.c(xmlResourceParser.getName()).a();
        iVarA.d(this.f1724a, attributeSet);
        int i6 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i6) {
                break;
            }
            int depth3 = xmlResourceParser.getDepth();
            int i7 = 3;
            if (depth3 < depth2 && next == 3) {
                break;
            }
            if (next == 2 && depth3 <= depth2) {
                String name = xmlResourceParser.getName();
                if ("argument".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, w0.a.f4914b);
                    String string = typedArrayObtainAttributes.getString(0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    d dVarD = d(typedArrayObtainAttributes, resources, i3);
                    if (iVarA.f1710k == null) {
                        iVarA.f1710k = new HashMap<>();
                    }
                    iVarA.f1710k.put(string, dVarD);
                    typedArrayObtainAttributes.recycle();
                } else {
                    if ("deepLink".equals(name)) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, w0.a.f4915c);
                        String string2 = typedArrayObtainAttributes2.getString(3);
                        String string3 = typedArrayObtainAttributes2.getString(i6);
                        String string4 = typedArrayObtainAttributes2.getString(2);
                        if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string4)) {
                            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                        }
                        String strReplace2 = string2 != null ? string2.replace("${applicationId}", this.f1724a.getPackageName()) : null;
                        if (TextUtils.isEmpty(string3)) {
                            strReplace = null;
                        } else {
                            strReplace = string3.replace("${applicationId}", this.f1724a.getPackageName());
                            if (strReplace.isEmpty()) {
                                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
                            }
                        }
                        h hVar = new h(strReplace2, strReplace, string4 != null ? string4.replace("${applicationId}", this.f1724a.getPackageName()) : null);
                        if (iVarA.f1708i == null) {
                            iVarA.f1708i = new ArrayList<>();
                        }
                        iVarA.f1708i.add(hVar);
                        typedArrayObtainAttributes2.recycle();
                    } else if ("action".equals(name)) {
                        TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, w0.a.f4913a);
                        int resourceId = typedArrayObtainAttributes3.getResourceId(0, 0);
                        c cVar = new c(typedArrayObtainAttributes3.getResourceId(i6, 0));
                        typedArrayObtainAttributes3.getBoolean(4, false);
                        typedArrayObtainAttributes3.getResourceId(7, -1);
                        typedArrayObtainAttributes3.getBoolean(8, false);
                        typedArrayObtainAttributes3.getResourceId(2, -1);
                        typedArrayObtainAttributes3.getResourceId(3, -1);
                        typedArrayObtainAttributes3.getResourceId(5, -1);
                        typedArrayObtainAttributes3.getResourceId(6, -1);
                        Bundle bundle = new Bundle();
                        int i8 = 1;
                        int depth4 = xmlResourceParser.getDepth() + 1;
                        int i9 = i3;
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            if (next2 == i8 || ((depth = xmlResourceParser.getDepth()) < depth4 && next2 == i7)) {
                                break;
                            }
                            if (next2 == 2 && depth <= depth4) {
                                if ("argument".equals(xmlResourceParser.getName())) {
                                    TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, w0.a.f4914b);
                                    String string5 = typedArrayObtainAttributes4.getString(0);
                                    if (string5 == null) {
                                        throw new XmlPullParserException("Arguments must have a name");
                                    }
                                    d dVarD2 = d(typedArrayObtainAttributes4, resources, i9);
                                    boolean z3 = dVarD2.f1656c;
                                    if (z3 && z3) {
                                        dVarD2.f1654a.d(bundle, string5, dVarD2.f1657d);
                                    }
                                    typedArrayObtainAttributes4.recycle();
                                }
                                i5 = i3;
                            } else {
                                int i10 = i9;
                                depth2 = depth2;
                                i5 = i10;
                            }
                            i7 = 3;
                            i8 = 1;
                            int i11 = depth2;
                            i9 = i5;
                            depth2 = i11;
                        }
                        i4 = depth2;
                        bundle.isEmpty();
                        i6 = 1;
                        if (!(!(iVarA instanceof a.C0015a))) {
                            throw new UnsupportedOperationException("Cannot add action " + resourceId + " to " + iVarA + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                        }
                        if (resourceId == 0) {
                            throw new IllegalArgumentException("Cannot have an action with actionId 0");
                        }
                        if (iVarA.f1709j == null) {
                            iVarA.f1709j = new o.i<>();
                        }
                        iVarA.f1709j.g(resourceId, cVar);
                        typedArrayObtainAttributes3.recycle();
                    } else {
                        i4 = depth2;
                        if ("include".equals(name) && (iVarA instanceof j)) {
                            TypedArray typedArrayObtainAttributes5 = resources.obtainAttributes(attributeSet, s.f1754c);
                            ((j) iVarA).e(c(typedArrayObtainAttributes5.getResourceId(0, 0)));
                            typedArrayObtainAttributes5.recycle();
                        } else if (iVarA instanceof j) {
                            ((j) iVarA).e(b(resources, xmlResourceParser, attributeSet, i3));
                        }
                    }
                    depth2 = i4;
                }
                i4 = depth2;
                depth2 = i4;
            }
        }
        return iVarA;
    }

    @SuppressLint({"ResourceType"})
    public j c(int i3) {
        int next;
        Resources resources = this.f1724a.getResources();
        XmlResourceParser xml = resources.getXml(i3);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e4) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i3) + " line " + xml.getLineNumber(), e4);
                }
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        i iVarB = b(resources, xml, attributeSetAsAttributeSet, i3);
        if (iVarB instanceof j) {
            j jVar = (j) iVarB;
            xml.close();
            return jVar;
        }
        throw new IllegalArgumentException("Root element <" + name + "> did not inflate into a NavGraph");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0087 A[PHI: r12
      0x0087: PHI (r12v29 androidx.navigation.o) = 
      (r12v14 androidx.navigation.o)
      (r12v15 androidx.navigation.o)
      (r12v16 androidx.navigation.o)
      (r12v17 androidx.navigation.o)
     binds: [B:29:0x0085, B:32:0x0090, B:35:0x009b, B:38:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    public final d d(TypedArray typedArray, Resources resources, int i3) throws XmlPullParserException {
        o oVarA;
        Object objE;
        o pVar;
        o oVar;
        String strSubstring;
        o pVar2;
        boolean z3 = typedArray.getBoolean(3, false);
        ThreadLocal<TypedValue> threadLocal = f1723c;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        if (string != null) {
            String resourcePackageName = resources.getResourcePackageName(i3);
            oVarA = o.f1733b;
            if (!"integer".equals(string)) {
                oVarA = o.f1735d;
                if (!"integer[]".equals(string)) {
                    oVarA = o.f1736e;
                    if (!"long".equals(string)) {
                        oVarA = o.f1737f;
                        if (!"long[]".equals(string)) {
                            oVarA = o.f1740i;
                            if (!"boolean".equals(string)) {
                                oVarA = o.f1741j;
                                if (!"boolean[]".equals(string)) {
                                    oVarA = o.f1742k;
                                    if (!"string".equals(string)) {
                                        o oVar2 = o.f1743l;
                                        if ("string[]".equals(string)) {
                                            oVarA = oVar2;
                                        } else {
                                            oVar2 = o.f1738g;
                                            if ("float".equals(string)) {
                                                oVarA = oVar2;
                                            } else {
                                                oVar2 = o.f1739h;
                                                if ("float[]".equals(string)) {
                                                    oVarA = oVar2;
                                                } else {
                                                    oVar2 = o.f1734c;
                                                    if ("reference".equals(string)) {
                                                        oVarA = oVar2;
                                                    } else if (!string.isEmpty()) {
                                                        try {
                                                            if (!string.startsWith(".") || resourcePackageName == null) {
                                                                strSubstring = string;
                                                            } else {
                                                                strSubstring = resourcePackageName + string;
                                                            }
                                                            if (string.endsWith("[]")) {
                                                                strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                                                                Class<?> cls = Class.forName(strSubstring);
                                                                if (!Parcelable.class.isAssignableFrom(cls)) {
                                                                    if (Serializable.class.isAssignableFrom(cls)) {
                                                                        pVar2 = new o.C0017o(cls);
                                                                    }
                                                                    throw new IllegalArgumentException(strSubstring + " is not Serializable or Parcelable.");
                                                                }
                                                                pVar2 = new o.m(cls);
                                                                oVarA = pVar2;
                                                            } else {
                                                                Class<?> cls2 = Class.forName(strSubstring);
                                                                if (Parcelable.class.isAssignableFrom(cls2)) {
                                                                    pVar2 = new o.n(cls2);
                                                                } else {
                                                                    if (!Enum.class.isAssignableFrom(cls2)) {
                                                                        if (Serializable.class.isAssignableFrom(cls2)) {
                                                                            pVar2 = new o.p(cls2);
                                                                        }
                                                                        throw new IllegalArgumentException(strSubstring + " is not Serializable or Parcelable.");
                                                                    }
                                                                    pVar2 = new o.l(cls2);
                                                                }
                                                                oVarA = pVar2;
                                                            }
                                                        } catch (ClassNotFoundException e4) {
                                                            throw new RuntimeException(e4);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            oVarA = null;
        }
        boolean z4 = true;
        if (typedArray.getValue(1, typedValue)) {
            o<Integer> oVar3 = o.f1734c;
            if (oVarA == oVar3) {
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    objE = Integer.valueOf(i4);
                } else {
                    if (typedValue.type != 16 || typedValue.data != 0) {
                        StringBuilder sbA = android.support.v4.media.b.a("unsupported value '");
                        sbA.append((Object) typedValue.string);
                        sbA.append("' for ");
                        sbA.append(oVarA.b());
                        sbA.append(". Must be a reference to a resource.");
                        throw new XmlPullParserException(sbA.toString());
                    }
                    objE = 0;
                }
            } else {
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    if (oVarA != null) {
                        StringBuilder sbA2 = android.support.v4.media.b.a("unsupported value '");
                        sbA2.append((Object) typedValue.string);
                        sbA2.append("' for ");
                        sbA2.append(oVarA.b());
                        sbA2.append(". You must use a \"");
                        throw new XmlPullParserException(androidx.activity.b.a(sbA2, "reference", "\" type to reference other resources."));
                    }
                    objE = Integer.valueOf(i5);
                    oVarA = oVar3;
                } else if (oVarA == o.f1742k) {
                    objE = typedArray.getString(1);
                } else {
                    int i6 = typedValue.type;
                    if (i6 == 3) {
                        String string2 = typedValue.string.toString();
                        if (oVarA == null) {
                            try {
                                try {
                                    try {
                                        try {
                                            oVar = o.f1733b;
                                            oVar.e(string2);
                                        } catch (IllegalArgumentException unused) {
                                            oVar = o.f1738g;
                                            oVar.e(string2);
                                        }
                                    } catch (IllegalArgumentException unused2) {
                                        oVar = o.f1742k;
                                    }
                                } catch (IllegalArgumentException unused3) {
                                    oVar = o.f1736e;
                                    oVar.e(string2);
                                }
                            } catch (IllegalArgumentException unused4) {
                                oVar = o.f1740i;
                                oVar.e(string2);
                            }
                            oVarA = oVar;
                        }
                        objE = oVarA.e(string2);
                    } else if (i6 == 4) {
                        oVarA = a(typedValue, oVarA, o.f1738g, string, "float");
                        objE = Float.valueOf(typedValue.getFloat());
                    } else if (i6 == 5) {
                        oVarA = a(typedValue, oVarA, o.f1733b, string, "dimension");
                        objE = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                    } else if (i6 == 18) {
                        oVarA = a(typedValue, oVarA, o.f1740i, string, "boolean");
                        objE = Boolean.valueOf(typedValue.data != 0);
                    } else {
                        if (i6 < 16 || i6 > 31) {
                            StringBuilder sbA3 = android.support.v4.media.b.a("unsupported argument type ");
                            sbA3.append(typedValue.type);
                            throw new XmlPullParserException(sbA3.toString());
                        }
                        o<Float> oVar4 = o.f1738g;
                        if (oVarA == oVar4) {
                            oVarA = a(typedValue, oVarA, oVar4, string, "float");
                            objE = Float.valueOf(typedValue.data);
                        } else {
                            oVarA = a(typedValue, oVarA, o.f1733b, string, "integer");
                            objE = Integer.valueOf(typedValue.data);
                        }
                    }
                }
            }
        } else {
            objE = null;
        }
        if (objE == null) {
            objE = null;
            z4 = false;
        }
        if (oVarA == null) {
            oVarA = null;
        }
        if (oVarA == null) {
            if (objE instanceof Integer) {
                pVar = o.f1733b;
            } else if (objE instanceof int[]) {
                pVar = o.f1735d;
            } else if (objE instanceof Long) {
                pVar = o.f1736e;
            } else if (objE instanceof long[]) {
                pVar = o.f1737f;
            } else if (objE instanceof Float) {
                pVar = o.f1738g;
            } else if (objE instanceof float[]) {
                pVar = o.f1739h;
            } else if (objE instanceof Boolean) {
                pVar = o.f1740i;
            } else if (objE instanceof boolean[]) {
                pVar = o.f1741j;
            } else if ((objE instanceof String) || objE == null) {
                pVar = o.f1742k;
            } else if (objE instanceof String[]) {
                pVar = o.f1743l;
            } else if (objE.getClass().isArray() && Parcelable.class.isAssignableFrom(objE.getClass().getComponentType())) {
                pVar = new o.m(objE.getClass().getComponentType());
            } else if (objE.getClass().isArray() && Serializable.class.isAssignableFrom(objE.getClass().getComponentType())) {
                pVar = new o.C0017o(objE.getClass().getComponentType());
            } else if (objE instanceof Parcelable) {
                pVar = new o.n(objE.getClass());
            } else if (objE instanceof Enum) {
                pVar = new o.l(objE.getClass());
            } else {
                if (!(objE instanceof Serializable)) {
                    StringBuilder sbA4 = android.support.v4.media.b.a("Object of type ");
                    sbA4.append(objE.getClass().getName());
                    sbA4.append(" is not supported for navigation arguments.");
                    throw new IllegalArgumentException(sbA4.toString());
                }
                pVar = new o.p(objE.getClass());
            }
            oVarA = pVar;
        }
        return new d(oVarA, z3, objE, z4);
    }
}
