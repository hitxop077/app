package net.one97.storefront.view.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.CustomDialog;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import net.one97.storefront.databinding.Tabbed1FilterPriceDesignBBinding;
import net.one97.storefront.listeners.IFilterValueListener;
import net.one97.storefront.listeners.ITabed1FilterValueListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.modal.grid.CJRFilterValue;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.customviews.Tabbed1CustomEditTextView;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FilterPriceSliderFragment extends SFTabbed1FilterDetailFragment implements IFilterValueListener, ITabed1FilterValueListener, Tabbed1CustomEditTextView.OnBackPressedListener {
    public static final String RUPEE_SYMBOL = "₹";
    public static final String TITLE = "title";
    static CustomAction fragCustomAction;
    private boolean fired = false;
    private CJRFilterItem mFilterItem;
    private Tabbed1FilterPriceDesignBBinding mFragmentBinding;
    private int mInitialFrom;
    private int mInitialTo;
    private PriceRangeSeekBar<Integer> mRangeBar;
    private int mSelectedFrom;
    private int mSelectedTo;
    private String mSymbol;

    private void addTextWatcher() {
        this.mFragmentBinding.fromTxt.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.storefront.view.fragment.AAnYcst
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.njNibPNp.lambda$addTextWatcher$2(view, z10);
            }
        });
        this.mFragmentBinding.toTxt.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.storefront.view.fragment.RFQ3AA8
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.njNibPNp.lambda$addTextWatcher$3(view, z10);
            }
        });
        this.mFragmentBinding.fromTxt.setOnBackPressedListener(this);
        this.mFragmentBinding.toTxt.setOnBackPressedListener(this);
        this.mFragmentBinding.fromTxt.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: net.one97.storefront.view.fragment.FilterPriceSliderFragment.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                if (i10 != 6) {
                    return false;
                }
                FilterPriceSliderFragment.this.mFragmentBinding.fromTxt.clearFocus();
                FilterPriceSliderFragment filterPriceSliderFragment = FilterPriceSliderFragment.this;
                filterPriceSliderFragment.hideSoftKeyboard(filterPriceSliderFragment.requireContext(), FilterPriceSliderFragment.this.mFragmentBinding.fromTxt);
                return false;
            }
        });
        this.mFragmentBinding.toTxt.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: net.one97.storefront.view.fragment.FilterPriceSliderFragment.2
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                if (i10 != 6) {
                    return false;
                }
                FilterPriceSliderFragment.this.mFragmentBinding.toTxt.clearFocus();
                FilterPriceSliderFragment filterPriceSliderFragment = FilterPriceSliderFragment.this;
                filterPriceSliderFragment.hideSoftKeyboard(filterPriceSliderFragment.requireContext(), FilterPriceSliderFragment.this.mFragmentBinding.toTxt);
                return false;
            }
        });
    }

    public static /* synthetic */ boolean catQJwg(View view, MotionEvent motionEvent) {
        motionEvent.getAction();
        return false;
    }

    private CJRFilterItem getFilterItem() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(SFConstants.KEY_FILTER_ITEM)) {
            return null;
        }
        return (CJRFilterItem) arguments.get(SFConstants.KEY_FILTER_ITEM);
    }

    private String getFilterValue() {
        int validValue = getValidValue(this.mFragmentBinding.fromTxt.getText(), this.mInitialFrom);
        int validValue2 = getValidValue(this.mFragmentBinding.toTxt.getText(), this.mInitialTo);
        if (!validEnteredValue(validValue2, validValue)) {
            return SFConstants.INVALID_FILTER_VALUE;
        }
        CJRFilterValue cJRFilterValue = this.mFilterItem.getFilterValues().get(0);
        if (validValue == cJRFilterValue.getAbsoluteMin() && validValue2 == cJRFilterValue.getAbsoluteMax()) {
            return "";
        }
        return validValue + "," + validValue2;
    }

    public static SFTabbed1FilterDetailFragment getInstance(CJRFilterItem cJRFilterItem, CustomAction customAction) {
        FilterPriceSliderFragment filterPriceSliderFragment = new FilterPriceSliderFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(SFConstants.KEY_FILTER_ITEM, cJRFilterItem);
        filterPriceSliderFragment.setArguments(bundle);
        fragCustomAction = customAction;
        return filterPriceSliderFragment;
    }

    private Drawable getSymbol(Context context, String str, float f10, int i10) {
        Paint paint = new Paint(1);
        paint.setTextSize(f10);
        paint.setColor(i10);
        paint.setTextAlign(Paint.Align.LEFT);
        float f11 = -paint.ascent();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (paint.measureText(str) + 0.5f), (int) ((paint.descent() + f11) - 5.0f), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawText(str, 0.0f, f11, paint);
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
    }

    private int getValidValue(Editable editable, int i10) {
        if (editable != null) {
            String string = editable.toString();
            if (string.contains("₹")) {
                string = string.substring(1);
            }
            try {
                if (TextUtils.isDigitsOnly(string)) {
                    return Integer.parseInt(string);
                }
            } catch (Exception unused) {
                return IntCompanionObject.MAX_VALUE;
            }
        }
        return i10;
    }

    private void handleDarkMode() {
        int iResolveColor = SFPaletteUtility.resolveColor(requireContext(), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, fragCustomAction));
        int iResolveColor2 = SFPaletteUtility.resolveColor(requireContext(), SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_7E7E7E, null, fragCustomAction));
        this.mFragmentBinding.fromTxtLayout.setHintTextColor(ColorStateList.valueOf(iResolveColor2));
        this.mFragmentBinding.toTxtLayout.setHintTextColor(ColorStateList.valueOf(iResolveColor2));
        this.mFragmentBinding.fromTxtLayout.setDefaultHintTextColor(ColorStateList.valueOf(iResolveColor2));
        this.mFragmentBinding.toTxtLayout.setDefaultHintTextColor(ColorStateList.valueOf(iResolveColor2));
        this.mFragmentBinding.fromTxtLayout.setBoxStrokeColor(iResolveColor2);
        this.mFragmentBinding.toTxtLayout.setBoxStrokeColor(iResolveColor2);
        this.mFragmentBinding.fromTxt.setTextColor(iResolveColor);
        this.mFragmentBinding.toTxt.setTextColor(iResolveColor);
        this.mFragmentBinding.fromTxt.setHintTextColor(iResolveColor2);
        this.mFragmentBinding.toTxt.setHintTextColor(iResolveColor2);
    }

    private boolean isValidRange(int i10, int i11) {
        return isValidValue(i11) && isValidValue(i10) && i10 > i11;
    }

    private boolean isValidValue(int i10) {
        return i10 >= this.mInitialFrom && i10 <= this.mInitialTo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addTextWatcher$2(View view, boolean z10) {
        if (z10) {
            return;
        }
        if (validEnteredValue(this.mSelectedTo, getValidValue(this.mFragmentBinding.fromTxt.getText(), this.mSelectedFrom))) {
            updateRangeSelection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addTextWatcher$3(View view, boolean z10) {
        if (z10 || !validEnteredValue(getValidValue(this.mFragmentBinding.toTxt.getText(), this.mSelectedTo), this.mSelectedFrom)) {
            return;
        }
        updateRangeSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupPriceSlider$0(PriceRangeSeekBar priceRangeSeekBar, Integer num, Integer num2) {
        this.mSelectedFrom = num.intValue();
        this.mSelectedTo = num2.intValue();
        updateEditText();
        this.mRangeBar.setSelected(true);
        this.mRangeBar.setNotifyWhileDragging(true);
    }

    private void setRange(PriceRangeSeekBar<Integer> priceRangeSeekBar, CJRFilterValue cJRFilterValue, CJRFilterValue cJRFilterValue2) {
        this.mInitialFrom = cJRFilterValue.getAbsoluteMin();
        this.mInitialTo = cJRFilterValue.getAbsoluteMax();
        this.mSymbol = cJRFilterValue.getFilterValuePrefix();
        int i10 = this.mInitialFrom;
        this.mSelectedFrom = i10;
        this.mSelectedTo = this.mInitialTo;
        priceRangeSeekBar.setRangeValues(Integer.valueOf(i10), Integer.valueOf(this.mInitialTo));
        if (cJRFilterValue2 != null && cJRFilterValue2.getAbsoluteMax() != -1) {
            int absoluteMin = cJRFilterValue2.getAbsoluteMin();
            int absoluteMin2 = this.mInitialFrom;
            if (absoluteMin >= absoluteMin2) {
                absoluteMin2 = cJRFilterValue2.getAbsoluteMin();
            }
            this.mSelectedFrom = absoluteMin2;
            int absoluteMax = cJRFilterValue2.getAbsoluteMax();
            int absoluteMax2 = this.mInitialTo;
            if (absoluteMax <= absoluteMax2) {
                absoluteMax2 = cJRFilterValue2.getAbsoluteMax();
            }
            this.mSelectedTo = absoluteMax2;
            updateRangeSelection();
        }
        updateEditText();
    }

    private void setRupeeSymbol() {
        String str = this.mSymbol;
        if (str == null || str.isEmpty()) {
            return;
        }
        Drawable symbol = getSymbol(this.mFragmentBinding.getRoot().getContext(), this.mSymbol, this.mFragmentBinding.fromTxt.getTextSize(), this.mFragmentBinding.fromTxt.getCurrentTextColor());
        this.mFragmentBinding.fromTxt.setCompoundDrawablesWithIntrinsicBounds(symbol, (Drawable) null, (Drawable) null, (Drawable) null);
        this.mFragmentBinding.toTxt.setCompoundDrawablesWithIntrinsicBounds(symbol, (Drawable) null, (Drawable) null, (Drawable) null);
        this.mFragmentBinding.fromTxt.setCompoundDrawablePadding(5);
        this.mFragmentBinding.toTxt.setCompoundDrawablePadding(5);
    }

    private void setupPriceSlider() {
        this.mRangeBar = this.mFragmentBinding.seekBar;
        if (this.mFilterItem.getFilterValues() == null || this.mFilterItem.getFilterValues().size() <= 0) {
            return;
        }
        setRange(this.mRangeBar, this.mFilterItem.getFilterValues().get(0), this.mFilterItem.getFilterAppliedRange());
        setRupeeSymbol();
        this.mRangeBar.setOnRangeSeekBarChangeListener(new PriceRangeSeekBar.OnRangeSeekBarChangeListener() { // from class: net.one97.storefront.view.fragment.LNd998w
            @Override // net.one97.storefront.customviews.PriceRangeSeekBar.OnRangeSeekBarChangeListener
            public final void onRangeSeekBarValuesChanged(PriceRangeSeekBar priceRangeSeekBar, Object obj, Object obj2) {
                this.eszJ2B0a.lambda$setupPriceSlider$0(priceRangeSeekBar, (Integer) obj, (Integer) obj2);
            }
        });
        this.mRangeBar.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.storefront.view.fragment.N1vNRFSd
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return FilterPriceSliderFragment.catQJwg(view, motionEvent);
            }
        });
        addTextWatcher();
        this.mRangeBar.setNotifyWhileDragging(true);
    }

    private void showErrorPopup(int i10, int i11) {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        int i12 = this.mInitialFrom;
        int i13 = this.mInitialTo;
        int i14 = this.mSelectedTo;
        if (i10 >= i14 && i10 != -1) {
            CustomDialog.showPrompt(activity, String.format(Locale.getDefault(), "Enter the price lesser than %1$d", Integer.valueOf(i14)));
            return;
        }
        int i15 = this.mSelectedFrom;
        if (i11 > i15 || i11 == -1) {
            CustomDialog.showPrompt(activity, String.format(Locale.getDefault(), "Enter the range value between %1$d and %2$d", Integer.valueOf(i12), Integer.valueOf(i13)));
        } else {
            CustomDialog.showPrompt(activity, String.format(Locale.getDefault(), "Enter the price greater than %1$d", Integer.valueOf(i15)));
        }
    }

    private void updateEditText() {
        if (this.mFragmentBinding == null) {
            return;
        }
        if (this.mFilterItem.getFilterAppliedRange() != null) {
            this.mFilterItem.getFilterAppliedRange().setAbsoluteMin(this.mSelectedFrom);
            this.mFilterItem.getFilterAppliedRange().setAbsoluteMax(this.mSelectedTo);
        }
        this.mFragmentBinding.setInitialFrom(String.valueOf(this.mSelectedFrom));
        this.mFragmentBinding.setInitialTo(String.valueOf(this.mSelectedTo));
    }

    private void updateRangeSelection() {
        PriceRangeSeekBar<Integer> priceRangeSeekBar = this.mRangeBar;
        if (priceRangeSeekBar != null) {
            priceRangeSeekBar.invalidate();
            this.mRangeBar.setSelectedMinValue(Integer.valueOf(this.mSelectedFrom));
            this.mRangeBar.setSelectedMaxValue(Integer.valueOf(this.mSelectedTo));
            this.mFilterItem.getFilterAppliedRange().setAbsoluteMin(this.mSelectedFrom);
            this.mFilterItem.getFilterAppliedRange().setAbsoluteMax(this.mSelectedTo);
        }
    }

    private boolean validEnteredValue(int i10, int i11) {
        if (isValidRange(i10, i11)) {
            this.mSelectedFrom = i11;
            this.mSelectedTo = i10;
            return true;
        }
        showErrorPopup(i11, i10);
        updateEditText();
        return false;
    }

    @Override // net.one97.storefront.listeners.ITabed1FilterValueListener
    public Pair<String, String> getUpdatedFilterCategoryTitleAndValues() {
        return new Pair<>(this.mFilterItem.getTitle(), getFilterValue());
    }

    @Override // net.one97.storefront.listeners.IFilterValueListener, net.one97.storefront.listeners.ITabed1FilterValueListener
    public Pair<String, String> getUpdatedFilterValues() {
        return new Pair<>(this.mFilterItem.getFilterParam(), getFilterValue());
    }

    public void hideSoftKeyboard(Context context, View view) {
        try {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    @Override // net.one97.storefront.view.customviews.Tabbed1CustomEditTextView.OnBackPressedListener
    public void onBackPressed() {
        Tabbed1FilterPriceDesignBBinding tabbed1FilterPriceDesignBBinding = this.mFragmentBinding;
        if (tabbed1FilterPriceDesignBBinding != null) {
            tabbed1FilterPriceDesignBBinding.fromTxt.clearFocus();
            this.mFragmentBinding.toTxt.clearFocus();
        }
    }

    @Override // net.one97.storefront.view.fragment.SFTabbed1FilterDetailFragment
    public void onClear(CJRFilterItem cJRFilterItem) {
        this.mFilterItem = cJRFilterItem;
        this.mSelectedFrom = this.mInitialFrom;
        this.mSelectedTo = this.mInitialTo;
        updateEditText();
        updateRangeSelection();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mFragmentBinding = (Tabbed1FilterPriceDesignBBinding) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, R.layout.tabbed1_filter_price_design_b, viewGroup, false);
        this.mFilterItem = getFilterItem();
        this.mFragmentBinding.setCustomAction(fragCustomAction);
        this.mFragmentBinding.setItem(this.mFilterItem);
        handleDarkMode();
        setupPriceSlider();
        return this.mFragmentBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Tabbed1FilterPriceDesignBBinding tabbed1FilterPriceDesignBBinding = this.mFragmentBinding;
        if (tabbed1FilterPriceDesignBBinding != null) {
            tabbed1FilterPriceDesignBBinding.fromTxt.clearFocus();
            this.mFragmentBinding.toTxt.clearFocus();
        }
        super.onStop();
    }
}
