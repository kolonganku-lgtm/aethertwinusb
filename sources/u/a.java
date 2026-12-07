package u;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import xyz.aethersx2.android.MemoryCardInfo;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4864h;

    public a(String str, int i3, Object obj, boolean z3) {
        this.f4857a = false;
        this.f4858b = str;
        this.f4859c = i3;
        this.f4857a = z3;
        c(obj);
    }

    public static void a(Context context, XmlPullParser xmlPullParser, HashMap<String, a> map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.f4884e);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        int i3 = 0;
        boolean z3 = false;
        Object objValueOf = null;
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i4);
            int i5 = 7;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z3 = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i3 = 6;
            } else if (index == 3) {
                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                i3 = 3;
            } else if (index == 2) {
                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                i3 = 4;
            } else {
                if (index == 7) {
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == 4) {
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 5) {
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                    i3 = 2;
                } else if (index == 6) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                    i3 = 1;
                } else if (index == 9) {
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                    i3 = 5;
                } else {
                    i5 = 8;
                    if (index == 8) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        if (resourceId == -1) {
                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        objValueOf = Integer.valueOf(resourceId);
                    }
                }
                i3 = i5;
            }
        }
        if (string != null && objValueOf != null) {
            map.put(string, new a(string, i3, objValueOf, z3));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void b(View view, HashMap<String, a> map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            a aVar = map.get(str);
            String strA = !aVar.f4857a ? i.f.a("set", str) : str;
            try {
                switch (p.g.a(aVar.f4859c)) {
                    case 0:
                        cls.getMethod(strA, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f4860d));
                        break;
                    case 1:
                        cls.getMethod(strA, Float.TYPE).invoke(view, Float.valueOf(aVar.f4861e));
                        break;
                    case 2:
                        cls.getMethod(strA, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f4864h));
                        break;
                    case 3:
                        Method method = cls.getMethod(strA, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f4864h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(strA, CharSequence.class).invoke(view, aVar.f4862f);
                        break;
                    case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                        cls.getMethod(strA, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f4863g));
                        break;
                    case 6:
                        cls.getMethod(strA, Float.TYPE).invoke(view, Float.valueOf(aVar.f4861e));
                        break;
                    case 7:
                        cls.getMethod(strA, Integer.TYPE).invoke(view, Integer.valueOf(aVar.f4860d));
                        break;
                }
            } catch (IllegalAccessException e4) {
                StringBuilder sbA = androidx.activity.result.d.a(" Custom Attribute \"", str, "\" not found on ");
                sbA.append(cls.getName());
                Log.e("TransitionLayout", sbA.toString());
                e4.printStackTrace();
            } catch (NoSuchMethodException e5) {
                Log.e("TransitionLayout", e5.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(strA);
                Log.e("TransitionLayout", sb.toString());
            } catch (InvocationTargetException e6) {
                StringBuilder sbA2 = androidx.activity.result.d.a(" Custom Attribute \"", str, "\" not found on ");
                sbA2.append(cls.getName());
                Log.e("TransitionLayout", sbA2.toString());
                e6.printStackTrace();
            }
        }
    }

    public void c(Object obj) {
        switch (p.g.a(this.f4859c)) {
            case 0:
            case 7:
                this.f4860d = ((Integer) obj).intValue();
                break;
            case 1:
                this.f4861e = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f4864h = ((Integer) obj).intValue();
                break;
            case 4:
                this.f4862f = (String) obj;
                break;
            case MemoryCardInfo.FILE_TYPE_PS1 /* 5 */:
                this.f4863g = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f4861e = ((Float) obj).floatValue();
                break;
        }
    }

    public a(a aVar, Object obj) {
        this.f4857a = false;
        this.f4858b = aVar.f4858b;
        this.f4859c = aVar.f4859c;
        c(obj);
    }
}
