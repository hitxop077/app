package gdf5s9oi;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 extends MY3jR {
    public int dNE3s;
    public int i2VlO;
    public LayoutInflater zigsCJW;

    public RFQ3AA8(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.i2VlO = i10;
        this.dNE3s = i10;
        this.zigsCJW = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // gdf5s9oi.MY3jR
    public View dUI84(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.zigsCJW.inflate(this.i2VlO, viewGroup, false);
    }

    @Override // gdf5s9oi.MY3jR
    public View oZ7qYn(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.zigsCJW.inflate(this.dNE3s, viewGroup, false);
    }
}
