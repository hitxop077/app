package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.android.chat.view.MenuItemListView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class H8UuVVi implements qxqs40.MY3jR {
    public final MenuItemListView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;

    public H8UuVVi(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, MenuItemListView menuItemListView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = menuItemListView;
    }

    public static H8UuVVi eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_menuitem_bottom_sheet, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static H8UuVVi eszJ2B0a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = com.paytm.android.chat.JmXmcSi.menuItemView;
        MenuItemListView menuItemListView = (MenuItemListView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (menuItemListView != null) {
            return new H8UuVVi(constraintLayout, constraintLayout, menuItemListView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
