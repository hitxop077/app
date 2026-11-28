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
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AfGFIA extends gdf5s9oi.RFQ3AA8 implements View.OnClickListener {
    public int aunfN;
    public final SearchableInfo bBHqyf;
    public int c7YX1WU9;
    public final WeakHashMap cOkM2;
    public final SearchView ca3iT;
    public int gzG2nSGx;
    public int kEFka3;
    public int lw3QOa;
    public int lxTJQA;
    public int nhkrxQ;
    public ColorStateList qLTwSRg;
    public final int sRtu3PUY;
    public final Context xnFvJEz;
    public boolean ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final TextView aXYSYCVY;
        public final ImageView eLbhX59K;
        public final TextView eszJ2B0a;
        public final ImageView ivfTYNl;
        public final ImageView zDWsfFRp;

        public MY3jR(View view) {
            this.eszJ2B0a = (TextView) view.findViewById(R.id.text1);
            this.aXYSYCVY = (TextView) view.findViewById(R.id.text2);
            this.eLbhX59K = (ImageView) view.findViewById(R.id.icon1);
            this.zDWsfFRp = (ImageView) view.findViewById(R.id.icon2);
            this.ivfTYNl = (ImageView) view.findViewById(phbrmr.XbU7b.edit_query);
        }
    }

    public AfGFIA(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.ytgMq = false;
        this.lw3QOa = 1;
        this.kEFka3 = -1;
        this.nhkrxQ = -1;
        this.gzG2nSGx = -1;
        this.aunfN = -1;
        this.lxTJQA = -1;
        this.c7YX1WU9 = -1;
        this.ca3iT = searchView;
        this.bBHqyf = searchableInfo;
        this.sRtu3PUY = searchView.getSuggestionCommitIconResId();
        this.xnFvJEz = context;
        this.cOkM2 = weakHashMap;
    }

    public static String sMxPLer(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String yxejkub(Cursor cursor, String str) {
        return sMxPLer(cursor, cursor.getColumnIndex(str));
    }

    public Cursor bsO5Vo(SearchableInfo searchableInfo, String str, int i10) {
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
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.xnFvJEz.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void c1pvtY(int i10) {
        this.lw3QOa = i10;
    }

    public final void eImdmIyv(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // gdf5s9oi.MY3jR, gdf5s9oi.AAnYcst.MY3jR
    public CharSequence eLbhX59K(Cursor cursor) {
        String strYxejkub;
        String strYxejkub2;
        if (cursor == null) {
            return null;
        }
        String strYxejkub3 = yxejkub(cursor, "suggest_intent_query");
        if (strYxejkub3 != null) {
            return strYxejkub3;
        }
        if (this.bBHqyf.shouldRewriteQueryFromData() && (strYxejkub2 = yxejkub(cursor, "suggest_intent_data")) != null) {
            return strYxejkub2;
        }
        if (!this.bBHqyf.shouldRewriteQueryFromText() || (strYxejkub = yxejkub(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strYxejkub;
    }

    public final void eTQUrp(String str, Drawable drawable) {
        if (drawable != null) {
            this.cOkM2.put(str, drawable.getConstantState());
        }
    }

    @Override // gdf5s9oi.MY3jR, gdf5s9oi.AAnYcst.MY3jR
    public void eszJ2B0a(Cursor cursor) {
        if (this.ytgMq) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.eszJ2B0a(cursor);
            if (cursor != null) {
                this.kEFka3 = cursor.getColumnIndex("suggest_text_1");
                this.nhkrxQ = cursor.getColumnIndex("suggest_text_2");
                this.gzG2nSGx = cursor.getColumnIndex("suggest_text_2_url");
                this.aunfN = cursor.getColumnIndex("suggest_icon_1");
                this.lxTJQA = cursor.getColumnIndex("suggest_icon_2");
                this.c7YX1WU9 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // gdf5s9oi.MY3jR, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewDUI84 = dUI84(this.xnFvJEz, aXYSYCVY(), viewGroup);
            if (viewDUI84 != null) {
                ((MY3jR) viewDUI84.getTag()).eszJ2B0a.setText(e10.toString());
            }
            return viewDUI84;
        }
    }

    @Override // gdf5s9oi.MY3jR, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewOZ7qYn = oZ7qYn(this.xnFvJEz, aXYSYCVY(), viewGroup);
            if (viewOZ7qYn != null) {
                ((MY3jR) viewOZ7qYn.getTag()).eszJ2B0a.setText(e10.toString());
            }
            return viewOZ7qYn;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // gdf5s9oi.MY3jR
    public void ivfTYNl(View view, Context context, Cursor cursor) {
        MY3jR mY3jR = (MY3jR) view.getTag();
        int i10 = this.c7YX1WU9;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (mY3jR.eszJ2B0a != null) {
            mK94T(mY3jR.eszJ2B0a, sMxPLer(cursor, this.kEFka3));
        }
        if (mY3jR.aXYSYCVY != null) {
            String strSMxPLer = sMxPLer(cursor, this.gzG2nSGx);
            CharSequence charSequenceQ1ORKN = strSMxPLer != null ? q1ORKN(strSMxPLer) : sMxPLer(cursor, this.nhkrxQ);
            if (TextUtils.isEmpty(charSequenceQ1ORKN)) {
                TextView textView = mY3jR.eszJ2B0a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    mY3jR.eszJ2B0a.setMaxLines(2);
                }
            } else {
                TextView textView2 = mY3jR.eszJ2B0a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    mY3jR.eszJ2B0a.setMaxLines(1);
                }
            }
            mK94T(mY3jR.aXYSYCVY, charSequenceQ1ORKN);
        }
        ImageView imageView = mY3jR.eLbhX59K;
        if (imageView != null) {
            eImdmIyv(imageView, oyaOvpOs(cursor), 4);
        }
        ImageView imageView2 = mY3jR.zDWsfFRp;
        if (imageView2 != null) {
            eImdmIyv(imageView2, n84TFkA9(cursor), 8);
        }
        int i12 = this.lw3QOa;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            mY3jR.ivfTYNl.setVisibility(8);
            return;
        }
        mY3jR.ivfTYNl.setVisibility(0);
        mY3jR.ivfTYNl.setTag(mY3jR.eszJ2B0a.getText());
        mY3jR.ivfTYNl.setOnClickListener(this);
    }

    public Drawable jAM6dcNA(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.xnFvJEz.getPackageManager().getResourcesForApplication(authority);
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

    public final void mK94T(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    public final Drawable mTWLV() {
        Drawable drawableUYRSwDm = uYRSwDm(this.bBHqyf.getSearchActivity());
        return drawableUYRSwDm != null ? drawableUYRSwDm : this.xnFvJEz.getPackageManager().getDefaultActivityIcon();
    }

    public final Drawable n84TFkA9(Cursor cursor) {
        int i10 = this.lxTJQA;
        if (i10 == -1) {
            return null;
        }
        return rtsRj(cursor.getString(i10));
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        nyeBEo(aXYSYCVY());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        nyeBEo(aXYSYCVY());
    }

    public final void nyeBEo(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // gdf5s9oi.RFQ3AA8, gdf5s9oi.MY3jR
    public View oZ7qYn(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewOZ7qYn = super.oZ7qYn(context, cursor, viewGroup);
        viewOZ7qYn.setTag(new MY3jR(viewOZ7qYn));
        ((ImageView) viewOZ7qYn.findViewById(phbrmr.XbU7b.edit_query)).setImageResource(this.sRtu3PUY);
        return viewOZ7qYn;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.ca3iT.wtGiK9b((CharSequence) tag);
        }
    }

    public final Drawable oyaOvpOs(Cursor cursor) {
        int i10 = this.aunfN;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableRtsRj = rtsRj(cursor.getString(i10));
        return drawableRtsRj != null ? drawableRtsRj : mTWLV();
    }

    public final CharSequence q1ORKN(CharSequence charSequence) {
        if (this.qLTwSRg == null) {
            TypedValue typedValue = new TypedValue();
            this.xnFvJEz.getTheme().resolveAttribute(phbrmr.MY3jR.textColorSearchUrl, typedValue, true);
            this.qLTwSRg = this.xnFvJEz.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.qLTwSRg, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    public final Drawable qLLw0g(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.cOkM2.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    public final Drawable rJCQt16(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return jAM6dcNA(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.xnFvJEz.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException unused2) {
                    uri.toString();
                    return drawableCreateFromStream;
                }
            } catch (Throwable th2) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                    uri.toString();
                }
                throw th2;
            }
        } catch (FileNotFoundException e10) {
            Objects.toString(uri);
            e10.getMessage();
            return null;
        }
        Objects.toString(uri);
        e10.getMessage();
        return null;
    }

    public final Drawable rtsRj(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.xnFvJEz.getPackageName() + "/" + i10;
            Drawable drawableQLLw0g = qLLw0g(str2);
            if (drawableQLLw0g != null) {
                return drawableQLLw0g;
            }
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.xnFvJEz, i10);
            eTQUrp(str2, drawableOsx7Pl0E);
            return drawableOsx7Pl0E;
        } catch (Resources.NotFoundException unused) {
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableQLLw0g2 = qLLw0g(str);
            if (drawableQLLw0g2 != null) {
                return drawableQLLw0g2;
            }
            Drawable drawableRJCQt16 = rJCQt16(Uri.parse(str));
            eTQUrp(str, drawableRJCQt16);
            return drawableRJCQt16;
        }
    }

    public final Drawable uTIfLNK0(ComponentName componentName) {
        PackageManager packageManager = this.xnFvJEz.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            componentName.flattenToShortString();
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.toString();
            return null;
        }
    }

    public final Drawable uYRSwDm(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.cOkM2.containsKey(strFlattenToShortString)) {
            Drawable drawableUTIfLNK0 = uTIfLNK0(componentName);
            this.cOkM2.put(strFlattenToShortString, drawableUTIfLNK0 != null ? drawableUTIfLNK0.getConstantState() : null);
            return drawableUTIfLNK0;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.cOkM2.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.xnFvJEz.getResources());
    }

    @Override // gdf5s9oi.AAnYcst.MY3jR
    public Cursor zDWsfFRp(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.ca3iT.getVisibility() == 0 && this.ca3iT.getWindowVisibility() == 0) {
            try {
                Cursor cursorBsO5Vo = bsO5Vo(this.bBHqyf, string, 50);
                if (cursorBsO5Vo != null) {
                    cursorBsO5Vo.getCount();
                    return cursorBsO5Vo;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }
}
