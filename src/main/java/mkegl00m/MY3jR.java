package mkegl00m;

import com.google.android.gms.common.data.DataHolder;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements AAnYcst {
    public final DataHolder njNibPNp;

    public MY3jR(DataHolder dataHolder) {
        this.njNibPNp = dataHolder;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        release();
    }

    @Override // mkegl00m.AAnYcst
    public int getCount() {
        DataHolder dataHolder = this.njNibPNp;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.getCount();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new RFQ3AA8(this);
    }

    @Override // com.google.android.gms.common.api.HicDZW
    public void release() {
        DataHolder dataHolder = this.njNibPNp;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
