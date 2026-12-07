package g0;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;
import xyz.aethersx2.android.FileHelper;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f3788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f3789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f3790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f3791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f3792h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f3795c;

    /* JADX INFO: renamed from: g0.a$a, reason: collision with other inner class name */
    public static class C0051a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f3796e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f3797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f3800d;

        static {
            for (int i3 = 0; i3 < 1792; i3++) {
                f3796e[i3] = Character.getDirectionality(i3);
            }
        }

        public C0051a(CharSequence charSequence, boolean z3) {
            this.f3797a = charSequence;
            this.f3798b = charSequence.length();
        }

        public byte a() {
            char cCharAt = this.f3797a.charAt(this.f3799c - 1);
            this.f3800d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f3797a, this.f3799c);
                this.f3799c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f3799c--;
            char c4 = this.f3800d;
            return c4 < 1792 ? f3796e[c4] : Character.getDirectionality(c4);
        }
    }

    static {
        c cVar = d.f3807c;
        f3788d = cVar;
        f3789e = Character.toString((char) 8206);
        f3790f = Character.toString((char) 8207);
        f3791g = new a(false, 2, cVar);
        f3792h = new a(true, 2, cVar);
    }

    public a(boolean z3, int i3, c cVar) {
        this.f3793a = z3;
        this.f3794b = i3;
        this.f3795c = cVar;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        C0051a c0051a = new C0051a(charSequence, false);
        c0051a.f3799c = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = c0051a.f3799c;
            if (i6 >= c0051a.f3798b || i3 != 0) {
                break;
            }
            char cCharAt = c0051a.f3797a.charAt(i6);
            c0051a.f3800d = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(c0051a.f3797a, c0051a.f3799c);
                c0051a.f3799c = Character.charCount(iCodePointAt) + c0051a.f3799c;
                directionality = Character.getDirectionality(iCodePointAt);
            } else {
                c0051a.f3799c++;
                char c4 = c0051a.f3800d;
                directionality = c4 < 1792 ? C0051a.f3796e[c4] : Character.getDirectionality(c4);
            }
            if (directionality != 0) {
                if (directionality == 1 || directionality == 2) {
                    if (i5 == 0) {
                        return 1;
                    }
                } else if (directionality != 9) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            i5++;
                            i4 = -1;
                            continue;
                        case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                        case 17:
                            i5++;
                            i4 = 1;
                            continue;
                        case 18:
                            i5--;
                            i4 = 0;
                            continue;
                    }
                }
            } else if (i5 == 0) {
                return -1;
            }
            i3 = i5;
        }
        if (i3 == 0) {
            return 0;
        }
        if (i4 != 0) {
            return i4;
        }
        while (c0051a.f3799c > 0) {
            switch (c0051a.a()) {
                case 14:
                case 15:
                    if (i3 == i5) {
                        return -1;
                    }
                    i5--;
                    break;
                case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                case 17:
                    if (i3 == i5) {
                        return 1;
                    }
                    i5--;
                    break;
                case 18:
                    i5++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        C0051a c0051a = new C0051a(charSequence, false);
        c0051a.f3799c = c0051a.f3798b;
        int i3 = 0;
        while (true) {
            int i4 = i3;
            while (true) {
                if (c0051a.f3799c <= 0) {
                    return 0;
                }
                byte bA = c0051a.a();
                if (bA != 0) {
                    if (bA == 1 || bA == 2) {
                        if (i4 == 0) {
                            return 1;
                        }
                        if (i3 == 0) {
                            break;
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i3 == i4) {
                                    return -1;
                                }
                                i4--;
                                break;
                            case FileHelper.FILESYSTEM_FIND_FILES /* 16 */:
                            case 17:
                                if (i3 == i4) {
                                    return 1;
                                }
                                i4--;
                                break;
                            case 18:
                                i4++;
                                break;
                            default:
                                if (i3 != 0) {
                                    break;
                                } else {
                                    break;
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i4 == 0) {
                        return -1;
                    }
                    if (i3 == 0) {
                        break;
                    }
                }
            }
            i3 = i4;
        }
    }

    public static a c() {
        Locale locale = Locale.getDefault();
        int i3 = e.f3812a;
        boolean z3 = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
        c cVar = f3788d;
        if (cVar == f3788d) {
            return z3 ? f3792h : f3791g;
        }
        return new a(z3, 2, cVar);
    }

    public CharSequence d(CharSequence charSequence, c cVar, boolean z3) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zB = ((d.c) cVar).b(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = "";
        if (((this.f3794b & 2) != 0) && z3) {
            boolean zB2 = ((d.c) (zB ? d.f3806b : d.f3805a)).b(charSequence, 0, charSequence.length());
            if (this.f3793a || !(zB2 || a(charSequence) == 1)) {
                str = (!this.f3793a || (zB2 && a(charSequence) != -1)) ? "" : f3790f;
            } else {
                str = f3789e;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zB != this.f3793a) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z3) {
            boolean zB3 = ((d.c) (zB ? d.f3806b : d.f3805a)).b(charSequence, 0, charSequence.length());
            if (!this.f3793a && (zB3 || b(charSequence) == 1)) {
                str2 = f3789e;
            } else if (this.f3793a && (!zB3 || b(charSequence) == -1)) {
                str2 = f3790f;
            }
            spannableStringBuilder.append((CharSequence) str2);
        }
        return spannableStringBuilder;
    }
}
