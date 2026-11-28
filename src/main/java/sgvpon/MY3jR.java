package sgvpon;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import fu36n3.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends ActionMode.Callback2 {
    public final RFQ3AA8 njNibPNp;

    public MY3jR(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.njNibPNp.zDWsfFRp(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return this.njNibPNp.ivfTYNl(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        this.njNibPNp.osx7Pl0E();
    }

    @Override // android.view.ActionMode.Callback2
    public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        HicDZW hicDZWELbhX59K = this.njNibPNp.eLbhX59K();
        if (rect != null) {
            rect.set((int) hicDZWELbhX59K.rjljd6i(), (int) hicDZWELbhX59K.q1ORKN(), (int) hicDZWELbhX59K.zPJpxWz(), (int) hicDZWELbhX59K.ivfTYNl());
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return this.njNibPNp.dUI84(actionMode, menu);
    }
}
