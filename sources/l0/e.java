package l0;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import i0.l;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l {
    public static CharSequence b(Context context, ClipData.Item item, int i3) {
        if ((i3 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    public static void c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // i0.l
    public i0.c a(View view, i0.c cVar) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + cVar);
        }
        int i3 = cVar.f4038b;
        if (i3 == 2) {
            return cVar;
        }
        int i4 = 0;
        if (i3 == 3) {
            TextView textView = (TextView) view;
            ClipData clipData = cVar.f4037a;
            Context context = textView.getContext();
            int i5 = cVar.f4039c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            while (i4 < clipData.getItemCount()) {
                CharSequence charSequenceB = b(context, clipData.getItemAt(i4), i5);
                if (charSequenceB != null) {
                    spannableStringBuilder.append(charSequenceB);
                }
                i4++;
            }
            c((Editable) textView.getText(), spannableStringBuilder);
            return null;
        }
        ClipData clipData2 = cVar.f4037a;
        int i6 = cVar.f4039c;
        TextView textView2 = (TextView) view;
        Editable editable = (Editable) textView2.getText();
        Context context2 = textView2.getContext();
        boolean z3 = false;
        while (i4 < clipData2.getItemCount()) {
            CharSequence charSequenceB2 = b(context2, clipData2.getItemAt(i4), i6);
            if (charSequenceB2 != null) {
                if (z3) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceB2);
                } else {
                    c(editable, charSequenceB2);
                    z3 = true;
                }
            }
            i4++;
        }
        return null;
    }
}
