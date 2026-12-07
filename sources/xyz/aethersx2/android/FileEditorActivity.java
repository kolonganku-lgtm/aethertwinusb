package xyz.aethersx2.android;

import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;
import e3.k;
import java.nio.charset.StandardCharsets;
import xyz.aethersx2.android.FileEditorActivity;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class FileEditorActivity extends k {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f5003v = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Uri f5004t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public EditText f5005u;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
        aVar.h(R.string.dialog_save_changes);
        aVar.b(R.string.file_editor_confim_save);
        final int i3 = 0;
        aVar.e(R.string.dialog_yes, new DialogInterface.OnClickListener(this) { // from class: e3.j0

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ FileEditorActivity f3633e;

            {
                this.f3633e = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                switch (i3) {
                    case 0:
                        FileEditorActivity fileEditorActivity = this.f3633e;
                        int i5 = FileEditorActivity.f5003v;
                        fileEditorActivity.u();
                        break;
                    default:
                        FileEditorActivity fileEditorActivity2 = this.f3633e;
                        int i6 = FileEditorActivity.f5003v;
                        fileEditorActivity2.setResult(0);
                        fileEditorActivity2.finish();
                        break;
                }
            }
        });
        final int i4 = 1;
        aVar.c(R.string.dialog_no, new DialogInterface.OnClickListener(this) { // from class: e3.j0

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ FileEditorActivity f3633e;

            {
                this.f3633e = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i5) {
                switch (i4) {
                    case 0:
                        FileEditorActivity fileEditorActivity = this.f3633e;
                        int i6 = FileEditorActivity.f5003v;
                        fileEditorActivity.u();
                        break;
                    default:
                        FileEditorActivity fileEditorActivity2 = this.f3633e;
                        int i7 = FileEditorActivity.f5003v;
                        fileEditorActivity2.setResult(0);
                        fileEditorActivity2.finish();
                        break;
                }
            }
        });
        aVar.d(R.string.dialog_cancel, e3.d.f3573k);
        aVar.a().show();
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, y.d, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(null);
        setContentView(R.layout.activity_file_editor);
        e.a aVarS = s();
        if (aVarS != null) {
            aVarS.m(true);
        }
        this.f5005u = (EditText) findViewById(R.id.text);
        Uri data = getIntent().getData();
        this.f5004t = data;
        if (data != null) {
            String documentNameFromUri = FileHelper.getDocumentNameFromUri(this, data);
            if (documentNameFromUri != null) {
                setTitle(documentNameFromUri);
            } else {
                setTitle(this.f5004t.getLastPathSegment());
            }
            byte[] bytesFromUri = FileHelper.readBytesFromUri(this, this.f5004t, 1048576);
            if (bytesFromUri != null) {
                this.f5005u.setText(new String(bytesFromUri, StandardCharsets.UTF_8));
            } else {
                this.f5005u.setText(R.string.file_editor_empty_file_template);
            }
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_file_editor, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R.id.save) {
            return super.onOptionsItemSelected(menuItem);
        }
        u();
        return true;
    }

    public final void u() {
        try {
            getContentResolver().openOutputStream(this.f5004t, "wt").write(this.f5005u.getText().toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception e4) {
            e4.printStackTrace();
            Toast.makeText(this, R.string.file_editor_failed_to_save_file, 1).show();
        }
        setResult(-1);
        finish();
    }
}
