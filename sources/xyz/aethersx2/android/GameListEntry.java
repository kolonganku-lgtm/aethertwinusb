package xyz.aethersx2.android;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Icon;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.nio.file.Paths;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class GameListEntry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f5019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f5026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f5027j;

    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        Unknown,
        /* JADX INFO: Fake field, exist only in values array */
        Nothing,
        /* JADX INFO: Fake field, exist only in values array */
        Intro,
        /* JADX INFO: Fake field, exist only in values array */
        Menu,
        /* JADX INFO: Fake field, exist only in values array */
        InGame,
        /* JADX INFO: Fake field, exist only in values array */
        Playable,
        /* JADX INFO: Fake field, exist only in values array */
        Perfect
    }

    public enum b {
        /* JADX INFO: Fake field, exist only in values array */
        NTSC_UC,
        /* JADX INFO: Fake field, exist only in values array */
        NTSC_J,
        /* JADX INFO: Fake field, exist only in values array */
        PAL,
        /* JADX INFO: Fake field, exist only in values array */
        Other
    }

    public enum c {
        Disc,
        Executable,
        Playlist
    }

    public GameListEntry(int i3, int i4, String str, String str2, String str3, long j3, String str4, int i5, int i6, String str5) {
        this.f5018a = b.values()[i3];
        this.f5019b = c.values()[i4];
        this.f5020c = str;
        this.f5021d = str2;
        this.f5022e = str3;
        this.f5023f = j3;
        this.f5024g = str4;
        this.f5025h = i5;
        this.f5026i = a.values()[i6];
        this.f5027j = str5;
    }

    public static boolean containsIgnoreCase(String str, String str2) {
        int length = str2.length();
        if (length == 0) {
            return true;
        }
        char lowerCase = Character.toLowerCase(str2.charAt(0));
        char upperCase = Character.toUpperCase(str2.charAt(0));
        for (int length2 = str.length() - length; length2 >= 0; length2--) {
            char cCharAt = str.charAt(length2);
            if ((cCharAt == lowerCase || cCharAt == upperCase) && str.regionMatches(true, length2, str2, 0, length)) {
                return true;
            }
        }
        return false;
    }

    public static Bitmap generateCover(Context context, String str) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.mipmap.cover_placeholder);
        if (bitmapDecodeResource == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), bitmapDecodeResource.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        TextPaint textPaint = new TextPaint(1);
        canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, textPaint);
        textPaint.setColor(Color.rgb(255, 255, 255));
        textPaint.setTextSize(75.0f);
        textPaint.setShadowLayer(1.0f, 0.0f, 1.0f, -12303292);
        textPaint.setTextAlign(Paint.Align.CENTER);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, canvas.getWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        canvas.save();
        canvas.translate(canvas.getWidth() / 2, (canvas.getHeight() / 2) - (staticLayout.getHeight() / 2));
        staticLayout.draw(canvas);
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public int getCRC() {
        return this.f5025h;
    }

    public a getCompatibilityRating() {
        return this.f5026i;
    }

    public String getCoverPath() {
        return this.f5027j;
    }

    public Icon getIconForLauncher(Context context) {
        Bitmap bitmapDecodeFile;
        String str = this.f5027j;
        if (str != null && str.length() > 0 && (bitmapDecodeFile = BitmapFactory.decodeFile(this.f5027j)) != null) {
            return Icon.createWithBitmap(bitmapDecodeFile);
        }
        if (generateCover(context, this.f5022e) != null) {
            return Icon.createWithResource(context, getTypeDrawableId(false));
        }
        return null;
    }

    public String getModifiedTime() {
        return this.f5024g;
    }

    public String getPath() {
        return this.f5020c;
    }

    public b getRegion() {
        return this.f5018a;
    }

    public String getSaveStatePath(Context context, int i3) {
        return Paths.get(context.getExternalFilesDir(null).getAbsolutePath(), "sstates", String.format("%s (%08X).%02d.p2s", this.f5021d, Integer.valueOf(this.f5025h), Integer.valueOf(i3))).toString();
    }

    public String getSerial() {
        return this.f5021d;
    }

    public long getSize() {
        return this.f5023f;
    }

    public String getTitle() {
        return this.f5022e;
    }

    public c getType() {
        return this.f5019b;
    }

    public int getTypeDrawableId(boolean z3) {
        int iOrdinal = this.f5019b.ordinal();
        if (iOrdinal == 1) {
            return R.drawable.ic_emblem_system;
        }
        if (iOrdinal != 2) {
            return z3 ? R.mipmap.cover_placeholder : R.drawable.ic_media_cdrom_case;
        }
        return R.drawable.ic_baseline_playlist_play_24;
    }

    public void setCoverPath(String str) {
        this.f5027j = str;
    }

    public boolean titleMatchesForSearch(String str) {
        return containsIgnoreCase(this.f5022e, str);
    }
}
