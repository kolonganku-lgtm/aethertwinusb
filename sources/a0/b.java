package a0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    public static abstract class a {

        /* JADX INFO: renamed from: a0.b$a$a, reason: collision with other inner class name */
        public class RunnableC0004a implements Runnable {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Typeface f15d;

            public RunnableC0004a(Typeface typeface) {
                this.f15d = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.e(this.f15d);
            }
        }

        /* JADX INFO: renamed from: a0.b$a$b, reason: collision with other inner class name */
        public class RunnableC0005b implements Runnable {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f17d;

            public RunnableC0005b(int i3) {
                this.f17d = i3;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f17d);
            }
        }

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i3, Handler handler) {
            c(handler).post(new RunnableC0005b(i3));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new RunnableC0004a(typeface));
        }

        public abstract void d(int i3);

        public abstract void e(Typeface typeface);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    public static Typeface a(Context context, int i3, TypedValue typedValue, int i4, a aVar, Handler handler, boolean z3, boolean z4) {
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            StringBuilder sbA = android.support.v4.media.b.a("Resource \"");
            sbA.append(resources.getResourceName(i3));
            sbA.append("\" (");
            sbA.append(Integer.toHexString(i3));
            sbA.append(") is not a Font: ");
            sbA.append(typedValue);
            throw new Resources.NotFoundException(sbA.toString());
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            Typeface typefaceA2 = b0.d.f2377b.a(b0.d.c(resources, i3, i4));
            if (typefaceA2 != null) {
                if (aVar != null) {
                    aVar.b(typefaceA2, handler);
                }
            } else if (!z4) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        a0.a.InterfaceC0003a interfaceC0003aA = a0.a.a(resources.getXml(i3), resources);
                        if (interfaceC0003aA == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (aVar != null) {
                                aVar.a(-3, handler);
                            }
                        } else {
                            typefaceA = b0.d.a(context, interfaceC0003aA, resources, i3, i4, aVar, handler, z3);
                        }
                    } else {
                        typefaceA2 = b0.d.b(context, resources, i3, string, i4);
                        if (aVar != null) {
                            if (typefaceA2 != null) {
                                aVar.b(typefaceA2, handler);
                            } else {
                                aVar.a(-3, handler);
                            }
                        }
                    }
                } catch (IOException e4) {
                    Log.e("ResourcesCompat", "Failed to read xml resource " + string, e4);
                    if (aVar != null) {
                        aVar.a(-3, handler);
                    }
                } catch (XmlPullParserException e5) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e5);
                    if (aVar != null) {
                        aVar.a(-3, handler);
                    }
                }
            }
            typefaceA = typefaceA2;
        } else if (aVar != null) {
            aVar.a(-3, handler);
        }
        if (typefaceA != null || aVar != null || z4) {
            return typefaceA;
        }
        StringBuilder sbA2 = android.support.v4.media.b.a("Font resource ID #0x");
        sbA2.append(Integer.toHexString(i3));
        sbA2.append(" could not be retrieved.");
        throw new Resources.NotFoundException(sbA2.toString());
    }
}
