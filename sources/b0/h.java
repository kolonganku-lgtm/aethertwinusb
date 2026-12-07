package b0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import f0.l;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class h extends i {
    @Override // b0.i
    public Typeface a(Context context, a0.a.b bVar, Resources resources, int i3) {
        try {
            a0.a.c[] cVarArr = bVar.f4a;
            int length = cVarArr.length;
            FontFamily.Builder builder = null;
            int i4 = 0;
            while (true) {
                int i5 = 1;
                if (i4 >= length) {
                    break;
                }
                a0.a.c cVar = cVarArr[i4];
                try {
                    Font.Builder weight = new Font.Builder(resources, cVar.f10f).setWeight(cVar.f6b);
                    if (!cVar.f7c) {
                        i5 = 0;
                    }
                    Font fontBuild = weight.setSlant(i5).setTtcIndex(cVar.f9e).setFontVariationSettings(cVar.f8d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
                i4++;
            }
            if (builder == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i3 & 1) != 0 ? 700 : 400, (i3 & 2) != 0 ? 1 : 0)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // b0.i
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = lVarArr.length;
            FontFamily.Builder builder = null;
            int i4 = 0;
            while (true) {
                int i5 = 1;
                if (i4 >= length) {
                    if (builder == null) {
                        return null;
                    }
                    return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i3 & 1) != 0 ? 700 : 400, (i3 & 2) != 0 ? 1 : 0)).build();
                }
                l lVar = lVarArr[i4];
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(lVar.f3752a, "r", cancellationSignal);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                        i4++;
                    } else {
                        try {
                            Font.Builder weight = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(lVar.f3754c);
                            if (!lVar.f3755d) {
                                i5 = 0;
                            }
                            Font fontBuild = weight.setSlant(i5).setTtcIndex(lVar.f3753b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
                i4++;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // b0.i
    public Typeface c(Context context, Resources resources, int i3, String str, int i4) {
        try {
            Font fontBuild = new Font.Builder(resources, i3).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // b0.i
    public l d(l[] lVarArr, int i3) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
