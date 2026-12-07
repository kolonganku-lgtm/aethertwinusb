package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class u implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f2935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f2936e;

    public u(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f2936e = vVar;
        this.f2935d = materialCalendarGridView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        t adapter = this.f2935d.getAdapter();
        if (i3 >= adapter.b() && i3 <= adapter.d()) {
            g.e eVar = this.f2936e.f2940f;
            long jLongValue = this.f2935d.getAdapter().getItem(i3).longValue();
            g.d dVar = (g.d) eVar;
            if (g.this.f2882a0.f2848f.i(jLongValue)) {
                g.this.Z.c(jLongValue);
                Iterator it = g.this.X.iterator();
                while (it.hasNext()) {
                    ((w) it.next()).a(g.this.Z.a());
                }
                g.this.f2887f0.getAdapter().f1956a.b();
                RecyclerView recyclerView = g.this.f2886e0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().f1956a.b();
                }
            }
        }
    }
}
