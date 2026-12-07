package a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static int a(Context context, int i3, int i4) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i3, typedValue, true);
        return typedValue.resourceId != 0 ? i3 : i4;
    }

    public static boolean b(TypedArray typedArray, int i3, int i4, boolean z3) {
        return typedArray.getBoolean(i3, typedArray.getBoolean(i4, z3));
    }

    public static int c(TypedArray typedArray, int i3, int i4, int i5) {
        return typedArray.getResourceId(i3, typedArray.getResourceId(i4, i5));
    }

    public static String d(TypedArray typedArray, int i3, int i4) {
        String string = typedArray.getString(i3);
        return string == null ? typedArray.getString(i4) : string;
    }

    public static CharSequence[] e(TypedArray typedArray, int i3, int i4) {
        CharSequence[] textArray = typedArray.getTextArray(i3);
        return textArray == null ? typedArray.getTextArray(i4) : textArray;
    }
}
