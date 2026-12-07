package e3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import xyz.aethersx2.android.MainActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class x extends androidx.fragment.app.n {
    public MainActivity X;

    public x(MainActivity mainActivity) {
        this.U = R.layout.fragment_empty_game_list;
        this.X = mainActivity;
    }

    @Override // androidx.fragment.app.n
    public void X(View view, Bundle bundle) {
        ((TextView) view.findViewById(R.id.supported_formats)).setText(E(R.string.main_activity_empty_game_list_supported_formats, ".bin/.iso (ISO Disc Images)\n.chd (Compressed Hunks of Data)\n.cso (Compressed ISO)\n.gz (Gzip Compressed ISO)"));
        ((Button) view.findViewById(R.id.add_game_directory)).setOnClickListener(new n(this));
    }
}
