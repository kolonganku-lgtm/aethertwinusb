package u;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f4865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4866b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4867c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SparseArray<a> f4868d = new SparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SparseArray<androidx.constraintlayout.widget.b> f4869e = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<C0080b> f4871b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f4873d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f4872c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.f4889j);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.f4870a = typedArrayObtainStyledAttributes.getResourceId(index, this.f4870a);
                } else if (index == 1) {
                    this.f4872c = typedArrayObtainStyledAttributes.getResourceId(index, this.f4872c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4872c);
                    context.getResources().getResourceName(this.f4872c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f4873d = bVar;
                        bVar.c((ConstraintLayout) LayoutInflater.from(context).inflate(this.f4872c, (ViewGroup) null));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public int a(float f4, float f5) {
            for (int i3 = 0; i3 < this.f4871b.size(); i3++) {
                if (this.f4871b.get(i3).a(f4, f5)) {
                    return i3;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: u.b$b, reason: collision with other inner class name */
    public static class C0080b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f4874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f4875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f4877d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4878e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f4879f;

        public C0080b(Context context, XmlPullParser xmlPullParser) {
            this.f4874a = Float.NaN;
            this.f4875b = Float.NaN;
            this.f4876c = Float.NaN;
            this.f4877d = Float.NaN;
            this.f4878e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.f4891l);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.f4878e = typedArrayObtainStyledAttributes.getResourceId(index, this.f4878e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4878e);
                    context.getResources().getResourceName(this.f4878e);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        this.f4879f = bVar;
                        bVar.c((ConstraintLayout) LayoutInflater.from(context).inflate(this.f4878e, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f4877d = typedArrayObtainStyledAttributes.getDimension(index, this.f4877d);
                } else if (index == 2) {
                    this.f4875b = typedArrayObtainStyledAttributes.getDimension(index, this.f4875b);
                } else if (index == 3) {
                    this.f4876c = typedArrayObtainStyledAttributes.getDimension(index, this.f4876c);
                } else if (index == 4) {
                    this.f4874a = typedArrayObtainStyledAttributes.getDimension(index, this.f4874a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean a(float f4, float f5) {
            if (!Float.isNaN(this.f4874a) && f4 < this.f4874a) {
                return false;
            }
            if (!Float.isNaN(this.f4875b) && f5 < this.f4875b) {
                return false;
            }
            if (Float.isNaN(this.f4876c) || f4 <= this.f4876c) {
                return Float.isNaN(this.f4877d) || f5 <= this.f4877d;
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public b(Context context, ConstraintLayout constraintLayout, int i3) {
        this.f4865a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                byte b4 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b4 = -1;
                            } else {
                                b4 = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b4 = -1;
                            } else {
                                b4 = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b4 = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b4 = -1;
                            } else {
                                b4 = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b4 = -1;
                            } else {
                                b4 = 3;
                            }
                            break;
                        default:
                            b4 = -1;
                            break;
                    }
                    if (b4 == 2) {
                        a aVar2 = new a(context, xml);
                        this.f4868d.put(aVar2.f4870a, aVar2);
                        aVar = aVar2;
                    } else if (b4 == 3) {
                        C0080b c0080b = new C0080b(context, xml);
                        if (aVar != null) {
                            aVar.f4871b.add(c0080b);
                        }
                    } else if (b4 == 4) {
                        a(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:81:0x0136  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.b.a aVarE;
        byte b4;
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlPullParser.getEventType();
                    androidx.constraintlayout.widget.b.a aVar = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlPullParser.getName();
                        } else if (eventType == 2) {
                            switch (xmlPullParser.getName()) {
                                case "Constraint":
                                    aVarE = bVar.e(context, Xml.asAttributeSet(xmlPullParser), false);
                                    break;
                                case "ConstraintOverride":
                                    aVarE = bVar.e(context, Xml.asAttributeSet(xmlPullParser), true);
                                    break;
                                case "Guideline":
                                    aVarE = bVar.e(context, Xml.asAttributeSet(xmlPullParser), false);
                                    androidx.constraintlayout.widget.b.C0012b c0012b = aVarE.f982d;
                                    c0012b.f999a = true;
                                    c0012b.f1001b = true;
                                    break;
                                case "Barrier":
                                    aVarE = bVar.e(context, Xml.asAttributeSet(xmlPullParser), false);
                                    aVarE.f982d.f1014h0 = 1;
                                    break;
                                case "PropertySet":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f980b.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "Transform":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f983e.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "Layout":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f982d.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "Motion":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f981c.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                    break;
                                case "CustomAttribute":
                                case "CustomMethod":
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    u.a.a(context, xmlPullParser, aVar.f984f);
                                    continue;
                                    break;
                                    break;
                                default:
                                    continue;
                                    break;
                            }
                            aVar = aVarE;
                        } else if (eventType == 3) {
                            String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        b4 = 3;
                                    } else {
                                        b4 = -1;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        b4 = 1;
                                    } else {
                                        b4 = -1;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        b4 = 2;
                                    } else {
                                        b4 = -1;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        b4 = 0;
                                    } else {
                                        b4 = -1;
                                    }
                                    break;
                                default:
                                    b4 = -1;
                                    break;
                            }
                            if (b4 == 0) {
                                this.f4869e.put(identifier, bVar);
                                return;
                            } else if (b4 == 1 || b4 == 2 || b4 == 3) {
                                bVar.f978c.put(Integer.valueOf(aVar.f979a), aVar);
                                aVar = null;
                            }
                        }
                        eventType = xmlPullParser.next();
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                } catch (XmlPullParserException e5) {
                    e5.printStackTrace();
                }
                this.f4869e.put(identifier, bVar);
                return;
            }
        }
    }
}
