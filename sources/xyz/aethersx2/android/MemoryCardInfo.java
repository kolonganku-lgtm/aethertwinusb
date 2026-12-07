package xyz.aethersx2.android;

import android.content.Context;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class MemoryCardInfo implements Comparable<MemoryCardInfo> {
    public static final int FILE_TYPE_PS1 = 5;
    public static final int FILE_TYPE_PS2_16MB = 2;
    public static final int FILE_TYPE_PS2_32MB = 3;
    public static final int FILE_TYPE_PS2_64MB = 4;
    public static final int FILE_TYPE_PS2_8MB = 1;
    public static final int FILE_TYPE_UNKNOWN = 0;
    public static final int TYPE_EMPTY = 0;
    public static final int TYPE_FILE = 1;
    public static final int TYPE_FOLDER = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5054h;

    public MemoryCardInfo(String str, String str2, int i3, int i4, int i5) {
        this.f5050d = str;
        this.f5051e = str2;
        this.f5052f = i3;
        this.f5053g = i4;
        this.f5054h = i5;
    }

    public String getDescription(Context context) {
        return String.format("%s (%s)", this.f5050d, getTypeDescription(context));
    }

    public int getFileType() {
        return this.f5053g;
    }

    public String getName() {
        return this.f5050d;
    }

    public String getPath() {
        return this.f5051e;
    }

    public int getSize() {
        return this.f5054h;
    }

    public int getType() {
        return this.f5052f;
    }

    public String getTypeDescription(Context context) {
        int i3 = this.f5052f;
        if (i3 == 0) {
            return context.getString(R.string.memory_card_empty_slot);
        }
        if (i3 != 1) {
            return i3 != 2 ? context.getString(R.string.memory_card_unknown_file) : context.getString(R.string.memory_card_type_description_folder);
        }
        int i4 = this.f5053g;
        if (i4 == 1) {
            return "PS2/8MB";
        }
        if (i4 == 2) {
            return "PS2/16MB";
        }
        if (i4 == 3) {
            return "PS2/32MB";
        }
        if (i4 != 4) {
            return i4 != 5 ? context.getString(R.string.memory_card_type_description_unknown_size) : "PS1/128KB";
        }
        return "PS2/64MB";
    }

    @Override // java.lang.Comparable
    public int compareTo(MemoryCardInfo memoryCardInfo) {
        if (memoryCardInfo == null) {
            return 1;
        }
        return this.f5050d.compareToIgnoreCase(memoryCardInfo.f5050d);
    }
}
