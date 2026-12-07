package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class v0 extends m0.c implements View.OnClickListener {
    public static final /* synthetic */ int B = 0;
    public int A;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final SearchView f810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchableInfo f811p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Context f812q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f813r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f814s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f815t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f816u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f817v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f818w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f819x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f820y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f821z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f826e;

        public a(View view) {
            this.f822a = (TextView) view.findViewById(R.id.text1);
            this.f823b = (TextView) view.findViewById(R.id.text2);
            this.f824c = (ImageView) view.findViewById(R.id.icon1);
            this.f825d = (ImageView) view.findViewById(R.id.icon2);
            this.f826e = (ImageView) view.findViewById(xyz.aethersx2.custom.R.id.edit_query);
        }
    }

    public v0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f815t = 1;
        this.f817v = -1;
        this.f818w = -1;
        this.f819x = -1;
        this.f820y = -1;
        this.f821z = -1;
        this.A = -1;
        this.f810o = searchView;
        this.f811p = searchableInfo;
        this.f814s = searchView.getSuggestionCommitIconResId();
        this.f812q = context;
        this.f813r = weakHashMap;
    }

    public static String h(Cursor cursor, int i3) {
        if (i3 == -1) {
            return null;
        }
        try {
            return cursor.getString(i3);
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e4);
            return null;
        }
    }

    @Override // m0.a
    public void a(View view, Context context, Cursor cursor) throws FileNotFoundException {
        Drawable drawableF;
        Drawable drawable;
        CharSequence charSequenceH;
        a aVar = (a) view.getTag();
        int i3 = this.A;
        int i4 = i3 != -1 ? cursor.getInt(i3) : 0;
        if (aVar.f822a != null) {
            String strH = h(cursor, this.f817v);
            TextView textView = aVar.f822a;
            textView.setText(strH);
            if (TextUtils.isEmpty(strH)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        if (aVar.f823b != null) {
            String strH2 = h(cursor, this.f819x);
            if (strH2 != null) {
                if (this.f816u == null) {
                    TypedValue typedValue = new TypedValue();
                    this.f812q.getTheme().resolveAttribute(xyz.aethersx2.custom.R.attr.textColorSearchUrl, typedValue, true);
                    this.f816u = this.f812q.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strH2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f816u, null), 0, strH2.length(), 33);
                charSequenceH = spannableString;
            } else {
                charSequenceH = h(cursor, this.f818w);
            }
            if (TextUtils.isEmpty(charSequenceH)) {
                TextView textView2 = aVar.f822a;
                if (textView2 != null) {
                    textView2.setSingleLine(false);
                    aVar.f822a.setMaxLines(2);
                }
            } else {
                TextView textView3 = aVar.f822a;
                if (textView3 != null) {
                    textView3.setSingleLine(true);
                    aVar.f822a.setMaxLines(1);
                }
            }
            TextView textView4 = aVar.f823b;
            textView4.setText(charSequenceH);
            if (TextUtils.isEmpty(charSequenceH)) {
                textView4.setVisibility(8);
            } else {
                textView4.setVisibility(0);
            }
        }
        ImageView imageView = aVar.f824c;
        if (imageView != null) {
            int i5 = this.f820y;
            if (i5 == -1) {
                drawableF = null;
            } else {
                drawableF = f(cursor.getString(i5));
                if (drawableF == null) {
                    ComponentName searchActivity = this.f811p.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    if (this.f813r.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = this.f813r.get(strFlattenToShortString);
                        drawableF = constantState == null ? null : constantState.newDrawable(this.f812q.getResources());
                    } else {
                        PackageManager packageManager = this.f812q.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + searchActivity.flattenToShortString());
                                    drawable = null;
                                }
                            } else {
                                drawable = null;
                            }
                        } catch (PackageManager.NameNotFoundException e4) {
                            Log.w("SuggestionsAdapter", e4.toString());
                        }
                        this.f813r.put(strFlattenToShortString, drawable == null ? null : drawable.getConstantState());
                        drawableF = drawable;
                    }
                    if (drawableF == null) {
                        drawableF = this.f812q.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableF);
            if (drawableF == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableF.setVisible(false, false);
                drawableF.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f825d;
        if (imageView2 != null) {
            int i6 = this.f821z;
            Drawable drawableF2 = i6 == -1 ? null : f(cursor.getString(i6));
            imageView2.setImageDrawable(drawableF2);
            if (drawableF2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableF2.setVisible(false, false);
                drawableF2.setVisible(true, false);
            }
        }
        int i7 = this.f815t;
        if (i7 != 2 && (i7 != 1 || (i4 & 1) == 0)) {
            aVar.f826e.setVisibility(8);
            return;
        }
        aVar.f826e.setVisibility(0);
        aVar.f826e.setTag(aVar.f822a.getText());
        aVar.f826e.setOnClickListener(this);
    }

    @Override // m0.a
    public void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f817v = cursor.getColumnIndex("suggest_text_1");
                this.f818w = cursor.getColumnIndex("suggest_text_2");
                this.f819x = cursor.getColumnIndex("suggest_text_2_url");
                this.f820y = cursor.getColumnIndex("suggest_icon_1");
                this.f821z = cursor.getColumnIndex("suggest_icon_2");
                this.A = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e4);
        }
    }

    @Override // m0.a
    public CharSequence c(Cursor cursor) {
        String strH;
        String strH2;
        if (cursor == null) {
            return null;
        }
        String strH3 = h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strH3 != null) {
            return strH3;
        }
        if (this.f811p.shouldRewriteQueryFromData() && (strH2 = h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strH2;
        }
        if (!this.f811p.shouldRewriteQueryFromText() || (strH = h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strH;
    }

    @Override // m0.a
    public View d(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewInflate = this.f4359n.inflate(this.f4357l, viewGroup, false);
        viewInflate.setTag(new a(viewInflate));
        ((ImageView) viewInflate.findViewById(xyz.aethersx2.custom.R.id.edit_query)).setImageResource(this.f814s);
        return viewInflate;
    }

    public Drawable e(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f812q.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    public final Drawable f(String str) throws FileNotFoundException {
        Drawable drawableE = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i3 = Integer.parseInt(str);
                String str2 = "android.resource://" + this.f812q.getPackageName() + "/" + i3;
                Drawable.ConstantState constantState = this.f813r.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Context context = this.f812q;
                Object obj = z.a.f5284a;
                Drawable drawable = context.getDrawable(i3);
                if (drawable != null) {
                    this.f813r.put(str2, drawable.getConstantState());
                }
                return drawable;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = this.f813r.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableE = e(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = this.f812q.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e4) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e4);
                            }
                            drawableE = drawableCreateFromStream;
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e5) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e5);
                            }
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e6) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e6.getMessage());
                }
                if (drawableE != null) {
                    this.f813r.put(str, drawableE.getConstantState());
                }
            }
        }
        return drawableE;
    }

    public Cursor g(SearchableInfo searchableInfo, String str, int i3) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i3 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i3));
        }
        return this.f812q.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // m0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i3, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View viewInflate = this.f4359n.inflate(this.f4358m, viewGroup, false);
            if (viewInflate != null) {
                ((a) viewInflate.getTag()).f822a.setText(e4.toString());
            }
            return viewInflate;
        }
    }

    @Override // m0.a, android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i3, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View viewD = d(this.f812q, this.f4348f, viewGroup);
            ((a) viewD.getTag()).f822a.setText(e4.toString());
            return viewD;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f4348f;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f4348f;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f810o.s((CharSequence) tag);
        }
    }
}
