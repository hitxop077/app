package gdf5s9oi;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends BaseAdapter implements Filterable, gdf5s9oi.AAnYcst.MY3jR {
    public C1377MY3jR fdmP9GD;
    public Cursor gmzPK;
    public boolean njNibPNp;
    public gdf5s9oi.AAnYcst pz7TsV;
    public boolean vo5p9AUA;
    public DataSetObserver vskcqLTQ;
    public int xINpNt2d;
    public Context zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends DataSetObserver {
        public AAnYcst() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            MY3jR mY3jR = MY3jR.this;
            mY3jR.njNibPNp = true;
            mY3jR.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            MY3jR mY3jR = MY3jR.this;
            mY3jR.njNibPNp = false;
            mY3jR.notifyDataSetInvalidated();
        }
    }

    /* JADX INFO: renamed from: gdf5s9oi.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1377MY3jR extends ContentObserver {
        public C1377MY3jR() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            MY3jR.this.rjljd6i();
        }
    }

    public MY3jR(Context context, Cursor cursor, boolean z10) {
        osx7Pl0E(context, cursor, z10 ? 1 : 2);
    }

    @Override // gdf5s9oi.AAnYcst.MY3jR
    public Cursor aXYSYCVY() {
        return this.gmzPK;
    }

    public abstract View dUI84(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract CharSequence eLbhX59K(Cursor cursor);

    public void eszJ2B0a(Cursor cursor) {
        Cursor cursorZPJpxWz = zPJpxWz(cursor);
        if (cursorZPJpxWz != null) {
            cursorZPJpxWz.close();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.njNibPNp || (cursor = this.gmzPK) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.njNibPNp) {
            return null;
        }
        this.gmzPK.moveToPosition(i10);
        if (view == null) {
            view = dUI84(this.zYD7SXW6, this.gmzPK, viewGroup);
        }
        ivfTYNl(view, this.zYD7SXW6, this.gmzPK);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.pz7TsV == null) {
            this.pz7TsV = new gdf5s9oi.AAnYcst(this);
        }
        return this.pz7TsV;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.njNibPNp || (cursor = this.gmzPK) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.gmzPK;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.njNibPNp && (cursor = this.gmzPK) != null && cursor.moveToPosition(i10)) {
            return this.gmzPK.getLong(this.xINpNt2d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.njNibPNp) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.gmzPK.moveToPosition(i10)) {
            if (view == null) {
                view = oZ7qYn(this.zYD7SXW6, this.gmzPK, viewGroup);
            }
            ivfTYNl(view, this.zYD7SXW6, this.gmzPK);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    public abstract void ivfTYNl(View view, Context context, Cursor cursor);

    public abstract View oZ7qYn(Context context, Cursor cursor, ViewGroup viewGroup);

    public void osx7Pl0E(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.vo5p9AUA = true;
        } else {
            this.vo5p9AUA = false;
        }
        boolean z10 = cursor != null;
        this.gmzPK = cursor;
        this.njNibPNp = z10;
        this.zYD7SXW6 = context;
        this.xINpNt2d = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.fdmP9GD = new C1377MY3jR();
            this.vskcqLTQ = new AAnYcst();
        } else {
            this.fdmP9GD = null;
            this.vskcqLTQ = null;
        }
        if (z10) {
            C1377MY3jR c1377MY3jR = this.fdmP9GD;
            if (c1377MY3jR != null) {
                cursor.registerContentObserver(c1377MY3jR);
            }
            DataSetObserver dataSetObserver = this.vskcqLTQ;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public void rjljd6i() {
        Cursor cursor;
        if (!this.vo5p9AUA || (cursor = this.gmzPK) == null || cursor.isClosed()) {
            return;
        }
        this.njNibPNp = this.gmzPK.requery();
    }

    public Cursor zPJpxWz(Cursor cursor) {
        Cursor cursor2 = this.gmzPK;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C1377MY3jR c1377MY3jR = this.fdmP9GD;
            if (c1377MY3jR != null) {
                cursor2.unregisterContentObserver(c1377MY3jR);
            }
            DataSetObserver dataSetObserver = this.vskcqLTQ;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.gmzPK = cursor;
        if (cursor == null) {
            this.xINpNt2d = -1;
            this.njNibPNp = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C1377MY3jR c1377MY3jR2 = this.fdmP9GD;
        if (c1377MY3jR2 != null) {
            cursor.registerContentObserver(c1377MY3jR2);
        }
        DataSetObserver dataSetObserver2 = this.vskcqLTQ;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.xINpNt2d = cursor.getColumnIndexOrThrow("_id");
        this.njNibPNp = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
