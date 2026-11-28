package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ListMenuItemView extends LinearLayout implements JQAVH.MY3jR, AbsListView.SelectionBoundsAdjuster {
    public boolean bBHqyf;
    public boolean cOkM2;
    public Context ca3iT;
    public LinearLayout dNE3s;
    public TextView fdmP9GD;
    public RadioButton gmzPK;
    public Drawable i2VlO;
    public W7Cnq5 njNibPNp;
    public ImageView pz7TsV;
    public LayoutInflater sRtu3PUY;
    public ImageView vo5p9AUA;
    public ImageView vskcqLTQ;
    public CheckBox xINpNt2d;
    public Drawable xnFvJEz;
    public boolean ytgMq;
    public TextView zYD7SXW6;
    public int zigsCJW;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.sRtu3PUY == null) {
            this.sRtu3PUY = LayoutInflater.from(getContext());
        }
        return this.sRtu3PUY;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.vskcqLTQ;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    public final void aXYSYCVY(View view, int i10) {
        LinearLayout linearLayout = this.dNE3s;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.pz7TsV;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.pz7TsV.getLayoutParams();
        rect.top += this.pz7TsV.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public final void dUI84() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(phbrmr.W7Cnq5.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.gmzPK = radioButton;
        eszJ2B0a(radioButton);
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public boolean eLbhX59K() {
        return false;
    }

    public final void eszJ2B0a(View view) {
        aXYSYCVY(view, -1);
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public W7Cnq5 getItemData() {
        return this.njNibPNp;
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public void ivfTYNl(W7Cnq5 w7Cnq5, int i10) {
        this.njNibPNp = w7Cnq5;
        setVisibility(w7Cnq5.isVisible() ? 0 : 8);
        setTitle(w7Cnq5.rjljd6i(this));
        setCheckable(w7Cnq5.isCheckable());
        setShortcut(w7Cnq5.eTQUrp(), w7Cnq5.dUI84());
        setIcon(w7Cnq5.getIcon());
        setEnabled(w7Cnq5.isEnabled());
        setSubMenuArrowVisible(w7Cnq5.hasSubMenu());
        setContentDescription(w7Cnq5.getContentDescription());
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.i2VlO);
        TextView textView = (TextView) findViewById(phbrmr.XbU7b.title);
        this.zYD7SXW6 = textView;
        int i10 = this.zigsCJW;
        if (i10 != -1) {
            textView.setTextAppearance(this.ca3iT, i10);
        }
        this.fdmP9GD = (TextView) findViewById(phbrmr.XbU7b.shortcut);
        ImageView imageView = (ImageView) findViewById(phbrmr.XbU7b.submenuarrow);
        this.vskcqLTQ = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.xnFvJEz);
        }
        this.pz7TsV = (ImageView) findViewById(phbrmr.XbU7b.group_divider);
        this.dNE3s = (LinearLayout) findViewById(phbrmr.XbU7b.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.vo5p9AUA != null && this.bBHqyf) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.vo5p9AUA.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public final void osx7Pl0E() {
        ImageView imageView = (ImageView) getInflater().inflate(phbrmr.W7Cnq5.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.vo5p9AUA = imageView;
        aXYSYCVY(imageView, 0);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.gmzPK == null && this.xINpNt2d == null) {
            return;
        }
        if (this.njNibPNp.uTIfLNK0()) {
            if (this.gmzPK == null) {
                dUI84();
            }
            compoundButton = this.gmzPK;
            view = this.xINpNt2d;
        } else {
            if (this.xINpNt2d == null) {
                zDWsfFRp();
            }
            compoundButton = this.xINpNt2d;
            view = this.gmzPK;
        }
        if (z10) {
            compoundButton.setChecked(this.njNibPNp.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.xINpNt2d;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.gmzPK;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.njNibPNp.uTIfLNK0()) {
            if (this.gmzPK == null) {
                dUI84();
            }
            compoundButton = this.gmzPK;
        } else {
            if (this.xINpNt2d == null) {
                zDWsfFRp();
            }
            compoundButton = this.xINpNt2d;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.ytgMq = z10;
        this.bBHqyf = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.pz7TsV;
        if (imageView != null) {
            imageView.setVisibility((this.cOkM2 || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.njNibPNp.mK94T() || this.ytgMq;
        if (z10 || this.bBHqyf) {
            ImageView imageView = this.vo5p9AUA;
            if (imageView == null && drawable == null && !this.bBHqyf) {
                return;
            }
            if (imageView == null) {
                osx7Pl0E();
            }
            if (drawable == null && !this.bBHqyf) {
                this.vo5p9AUA.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.vo5p9AUA;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.vo5p9AUA.getVisibility() != 0) {
                this.vo5p9AUA.setVisibility(0);
            }
        }
    }

    public void setShortcut(boolean z10, char c10) {
        int i10 = (z10 && this.njNibPNp.eTQUrp()) ? 0 : 8;
        if (i10 == 0) {
            this.fdmP9GD.setText(this.njNibPNp.oZ7qYn());
        }
        if (this.fdmP9GD.getVisibility() != i10) {
            this.fdmP9GD.setVisibility(i10);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.zYD7SXW6.getVisibility() != 8) {
                this.zYD7SXW6.setVisibility(8);
            }
        } else {
            this.zYD7SXW6.setText(charSequence);
            if (this.zYD7SXW6.getVisibility() != 0) {
                this.zYD7SXW6.setVisibility(0);
            }
        }
    }

    public final void zDWsfFRp() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(phbrmr.W7Cnq5.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.xINpNt2d = checkBox;
        eszJ2B0a(checkBox);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(getContext(), attributeSet, phbrmr.JQAVH.MenuView, i10, 0);
        this.i2VlO = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.MenuView_android_itemBackground);
        this.zigsCJW = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.MenuView_android_itemTextAppearance, -1);
        this.bBHqyf = uvR31TdBsO5Vo.eszJ2B0a(phbrmr.JQAVH.MenuView_preserveIconSpacing, false);
        this.ca3iT = context;
        this.xnFvJEz = uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, phbrmr.MY3jR.dropDownListViewStyle, 0);
        this.cOkM2 = typedArrayObtainStyledAttributes.hasValue(0);
        uvR31TdBsO5Vo.c1pvtY();
        typedArrayObtainStyledAttributes.recycle();
    }
}
