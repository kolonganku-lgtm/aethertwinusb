package e3;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import xyz.aethersx2.android.NativeLibrary;
import xyz.aethersx2.custom.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends androidx.fragment.app.l {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f3552p0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public DialogInterface.OnDismissListener f3553n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public View.OnClickListener f3554o0;

    @Override // androidx.fragment.app.n
    public View O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_add_patch_code, viewGroup, false);
    }

    @Override // androidx.fragment.app.n
    public void X(View view, Bundle bundle) {
        final int i3 = 0;
        ((Button) view.findViewById(R.id.add)).setOnClickListener(new View.OnClickListener(this) { // from class: e3.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f3544e;

            {
                this.f3544e = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        b bVar = this.f3544e;
                        int i4 = b.f3552p0;
                        View view3 = bVar.H;
                        String string = ((EditText) view3.findViewById(R.id.code_name)).getText().toString();
                        String string2 = ((EditText) view3.findViewById(R.id.code_body)).getText().toString();
                        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
                            Toast.makeText(bVar.m(), R.string.add_patch_code_empty, 0).show();
                        } else if (!NativeLibrary.addPatch(string, string2)) {
                            Toast.makeText(bVar.m(), R.string.add_patch_code_failure, 0).show();
                        } else {
                            Toast.makeText(bVar.m(), bVar.E(R.string.add_patch_code_success, string), 1).show();
                            DialogInterface.OnDismissListener onDismissListener = bVar.f3553n0;
                            if (onDismissListener != null) {
                                onDismissListener.onDismiss(bVar.f1389i0);
                            }
                            bVar.r0(false, false);
                        }
                        break;
                    case 1:
                        b bVar2 = this.f3544e;
                        DialogInterface.OnDismissListener onDismissListener2 = bVar2.f3553n0;
                        if (onDismissListener2 != null) {
                            onDismissListener2.onDismiss(bVar2.f1389i0);
                        }
                        View.OnClickListener onClickListener = bVar2.f3554o0;
                        if (onClickListener != null) {
                            onClickListener.onClick(view2);
                        }
                        bVar2.r0(false, false);
                        break;
                    default:
                        b bVar3 = this.f3544e;
                        DialogInterface.OnDismissListener onDismissListener3 = bVar3.f3553n0;
                        if (onDismissListener3 != null) {
                            onDismissListener3.onDismiss(bVar3.f1389i0);
                        }
                        bVar3.r0(false, false);
                        break;
                }
            }
        });
        final int i4 = 1;
        ((Button) view.findViewById(R.id.import_from_file)).setOnClickListener(new View.OnClickListener(this) { // from class: e3.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f3544e;

            {
                this.f3544e = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i4) {
                    case 0:
                        b bVar = this.f3544e;
                        int i5 = b.f3552p0;
                        View view3 = bVar.H;
                        String string = ((EditText) view3.findViewById(R.id.code_name)).getText().toString();
                        String string2 = ((EditText) view3.findViewById(R.id.code_body)).getText().toString();
                        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
                            Toast.makeText(bVar.m(), R.string.add_patch_code_empty, 0).show();
                        } else if (!NativeLibrary.addPatch(string, string2)) {
                            Toast.makeText(bVar.m(), R.string.add_patch_code_failure, 0).show();
                        } else {
                            Toast.makeText(bVar.m(), bVar.E(R.string.add_patch_code_success, string), 1).show();
                            DialogInterface.OnDismissListener onDismissListener = bVar.f3553n0;
                            if (onDismissListener != null) {
                                onDismissListener.onDismiss(bVar.f1389i0);
                            }
                            bVar.r0(false, false);
                        }
                        break;
                    case 1:
                        b bVar2 = this.f3544e;
                        DialogInterface.OnDismissListener onDismissListener2 = bVar2.f3553n0;
                        if (onDismissListener2 != null) {
                            onDismissListener2.onDismiss(bVar2.f1389i0);
                        }
                        View.OnClickListener onClickListener = bVar2.f3554o0;
                        if (onClickListener != null) {
                            onClickListener.onClick(view2);
                        }
                        bVar2.r0(false, false);
                        break;
                    default:
                        b bVar3 = this.f3544e;
                        DialogInterface.OnDismissListener onDismissListener3 = bVar3.f3553n0;
                        if (onDismissListener3 != null) {
                            onDismissListener3.onDismiss(bVar3.f1389i0);
                        }
                        bVar3.r0(false, false);
                        break;
                }
            }
        });
        final int i5 = 2;
        ((Button) view.findViewById(R.id.cancel)).setOnClickListener(new View.OnClickListener(this) { // from class: e3.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f3544e;

            {
                this.f3544e = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i5) {
                    case 0:
                        b bVar = this.f3544e;
                        int i6 = b.f3552p0;
                        View view3 = bVar.H;
                        String string = ((EditText) view3.findViewById(R.id.code_name)).getText().toString();
                        String string2 = ((EditText) view3.findViewById(R.id.code_body)).getText().toString();
                        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
                            Toast.makeText(bVar.m(), R.string.add_patch_code_empty, 0).show();
                        } else if (!NativeLibrary.addPatch(string, string2)) {
                            Toast.makeText(bVar.m(), R.string.add_patch_code_failure, 0).show();
                        } else {
                            Toast.makeText(bVar.m(), bVar.E(R.string.add_patch_code_success, string), 1).show();
                            DialogInterface.OnDismissListener onDismissListener = bVar.f3553n0;
                            if (onDismissListener != null) {
                                onDismissListener.onDismiss(bVar.f1389i0);
                            }
                            bVar.r0(false, false);
                        }
                        break;
                    case 1:
                        b bVar2 = this.f3544e;
                        DialogInterface.OnDismissListener onDismissListener2 = bVar2.f3553n0;
                        if (onDismissListener2 != null) {
                            onDismissListener2.onDismiss(bVar2.f1389i0);
                        }
                        View.OnClickListener onClickListener = bVar2.f3554o0;
                        if (onClickListener != null) {
                            onClickListener.onClick(view2);
                        }
                        bVar2.r0(false, false);
                        break;
                    default:
                        b bVar3 = this.f3544e;
                        DialogInterface.OnDismissListener onDismissListener3 = bVar3.f3553n0;
                        if (onDismissListener3 != null) {
                            onDismissListener3.onDismiss(bVar3.f1389i0);
                        }
                        bVar3.r0(false, false);
                        break;
                }
            }
        });
        DialogInterface.OnDismissListener onDismissListener = this.f3553n0;
        if (onDismissListener != null) {
            this.f1389i0.setOnDismissListener(onDismissListener);
        }
    }
}
