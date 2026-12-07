package xyz.aethersx2.android;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import e3.n;
import java.util.Objects;
import xyz.aethersx2.android.CreateMemoryCardActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class CreateMemoryCardActivity extends e.e {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f4974u = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.material.datepicker.c f4975q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RadioButton[] f4976r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4977s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4978t = -1;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            if (string.length() > 0) {
                if (string.endsWith(".ps2")) {
                    ((EditText) CreateMemoryCardActivity.this.f4975q.f2874h).setSelection(string.length() - 4);
                    if (string.equals(".ps2")) {
                        ((EditText) CreateMemoryCardActivity.this.f4975q.f2874h).setText("");
                    }
                } else {
                    if (string.equals(string + ".ps2")) {
                        ((EditText) CreateMemoryCardActivity.this.f4975q.f2874h).setSelection(string.length() - 4);
                    } else {
                        ((EditText) CreateMemoryCardActivity.this.f4975q.f2874h).setText(string + ".ps2");
                    }
                }
            }
            CreateMemoryCardActivity createMemoryCardActivity = CreateMemoryCardActivity.this;
            int i3 = CreateMemoryCardActivity.f4974u;
            createMemoryCardActivity.u();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        finish();
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_create_memory_card, (ViewGroup) null, false);
        int i3 = R.id.create;
        Button button = (Button) u0.a.b(viewInflate, R.id.create);
        if (button != null) {
            i3 = R.id.mcFile16MB;
            RadioButton radioButton = (RadioButton) u0.a.b(viewInflate, R.id.mcFile16MB);
            if (radioButton != null) {
                i3 = R.id.mcFile32MB;
                RadioButton radioButton2 = (RadioButton) u0.a.b(viewInflate, R.id.mcFile32MB);
                if (radioButton2 != null) {
                    i3 = R.id.mcFile64MB;
                    RadioButton radioButton3 = (RadioButton) u0.a.b(viewInflate, R.id.mcFile64MB);
                    if (radioButton3 != null) {
                        i3 = R.id.mcFile8MB;
                        RadioButton radioButton4 = (RadioButton) u0.a.b(viewInflate, R.id.mcFile8MB);
                        if (radioButton4 != null) {
                            i3 = R.id.mcFolder;
                            RadioButton radioButton5 = (RadioButton) u0.a.b(viewInflate, R.id.mcFolder);
                            if (radioButton5 != null) {
                                i3 = R.id.name;
                                EditText editText = (EditText) u0.a.b(viewInflate, R.id.name);
                                if (editText != null) {
                                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                                    this.f4975q = new com.google.android.material.datepicker.c(linearLayout, button, radioButton, radioButton2, radioButton3, radioButton4, radioButton5, editText);
                                    setContentView(linearLayout);
                                    e.a aVarS = s();
                                    if (aVarS != null) {
                                        aVarS.m(true);
                                    }
                                    ((EditText) this.f4975q.f2874h).addTextChangedListener(new a());
                                    com.google.android.material.datepicker.c cVar = this.f4975q;
                                    RadioButton[] radioButtonArr = {(RadioButton) cVar.f2872f, (RadioButton) cVar.f2869c, (RadioButton) cVar.f2870d, (RadioButton) cVar.f2871e, (RadioButton) cVar.f2873g};
                                    this.f4976r = radioButtonArr;
                                    for (RadioButton radioButton6 : radioButtonArr) {
                                        radioButton6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e3.w
                                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                                                CreateMemoryCardActivity createMemoryCardActivity = this.f3705a;
                                                int i4 = CreateMemoryCardActivity.f4974u;
                                                Objects.requireNonNull(createMemoryCardActivity);
                                                if (z3) {
                                                    for (RadioButton radioButton7 : createMemoryCardActivity.f4976r) {
                                                        if (radioButton7 != compoundButton) {
                                                            radioButton7.setChecked(false);
                                                        }
                                                    }
                                                    if (((RadioButton) createMemoryCardActivity.f4975q.f2872f).isChecked()) {
                                                        createMemoryCardActivity.f4977s = 1;
                                                        createMemoryCardActivity.f4978t = 1;
                                                    } else if (((RadioButton) createMemoryCardActivity.f4975q.f2869c).isChecked()) {
                                                        createMemoryCardActivity.f4977s = 1;
                                                        createMemoryCardActivity.f4978t = 2;
                                                    } else if (((RadioButton) createMemoryCardActivity.f4975q.f2870d).isChecked()) {
                                                        createMemoryCardActivity.f4977s = 1;
                                                        createMemoryCardActivity.f4978t = 3;
                                                    } else if (((RadioButton) createMemoryCardActivity.f4975q.f2871e).isChecked()) {
                                                        createMemoryCardActivity.f4977s = 1;
                                                        createMemoryCardActivity.f4978t = 4;
                                                    } else if (((RadioButton) createMemoryCardActivity.f4975q.f2873g).isChecked()) {
                                                        createMemoryCardActivity.f4977s = 2;
                                                        createMemoryCardActivity.f4978t = 0;
                                                    } else {
                                                        createMemoryCardActivity.f4977s = -1;
                                                        createMemoryCardActivity.f4978t = -1;
                                                    }
                                                    createMemoryCardActivity.u();
                                                }
                                            }
                                        });
                                    }
                                    ((Button) this.f4975q.f2868b).setOnClickListener(new n(this));
                                    u();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public final void u() {
        if (this.f4977s < 0 || TextUtils.isEmpty(((EditText) this.f4975q.f2874h).getText().toString())) {
            ((Button) this.f4975q.f2868b).setEnabled(false);
        } else {
            ((Button) this.f4975q.f2868b).setEnabled(true);
        }
    }
}
