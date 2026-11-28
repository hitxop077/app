package net.one97.paytm.nativesdk.instruments.netbanking.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SectionIndexer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.theme.SafeColors;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class IndexFastScrollRecyclerSection extends RecyclerView.JQAVH {
    private static final int WHAT_FADE_PREVIEW = 1;
    AttributeSet attrs;
    private int indexPaintPaintColor;
    private int indexbarBackgroudAlpha;
    private String indexbarBackgroudColor;
    private String indexbarHighLateTextColor;
    private String indexbarTextColor;
    private final Context mContext;
    private float mCustomIndexbarHeight;
    private float mDensity;
    private float mIndexbarMargin;
    private RectF mIndexbarRect;
    private float mIndexbarWidth;
    private int mListViewHeight;
    private int mListViewWidth;
    private float mPreviewPadding;
    private RecyclerView mRecyclerView;
    private float mScaledDensity;
    private int setIndexBarCornerRadius;
    private int setIndexTextSize;
    private float setIndexbarMargin;
    private float setIndexbarWidth;
    private int setPreviewPadding;
    private float mIndexbarMarginTop = 150.0f;
    private int mCurrentSection = -1;
    private boolean mIsIndexing = false;
    private SectionIndexer mIndexer = null;
    private String[] mSections = null;
    private boolean previewVisibility = true;
    private Typeface setTypeface = null;
    private Boolean setIndexBarVisibility = Boolean.TRUE;
    private Boolean setSetIndexBarHighLateTextVisibility = Boolean.FALSE;
    private Handler mHandler = new Handler() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.IndexFastScrollRecyclerSection.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                IndexFastScrollRecyclerSection.this.mRecyclerView.invalidate();
            }
        }
    };

    public IndexFastScrollRecyclerSection(Context context, IndexFastScrollRecyclerView indexFastScrollRecyclerView) {
        this.mRecyclerView = null;
        this.mContext = context;
        this.indexPaintPaintColor = SafeColors.color(context, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light);
        this.setIndexTextSize = indexFastScrollRecyclerView.setIndexTextSize;
        this.setIndexbarWidth = indexFastScrollRecyclerView.mIndexbarWidth;
        this.setIndexbarMargin = indexFastScrollRecyclerView.mIndexbarMargin;
        this.setPreviewPadding = indexFastScrollRecyclerView.mPreviewPadding;
        this.setIndexBarCornerRadius = indexFastScrollRecyclerView.mIndexBarCornerRadius;
        this.indexbarBackgroudColor = indexFastScrollRecyclerView.mIndexbarBackgroudColor;
        this.indexbarTextColor = indexFastScrollRecyclerView.mIndexbarTextColor;
        this.indexbarHighLateTextColor = indexFastScrollRecyclerView.mIndexbarHighLateTextColor;
        this.indexbarBackgroudAlpha = convertTransparentValueToBackgroundAlpha(indexFastScrollRecyclerView.mIndexBarTransparentValue);
        this.mDensity = context.getResources().getDisplayMetrics().density;
        this.mScaledDensity = context.getResources().getDisplayMetrics().scaledDensity;
        this.mRecyclerView = indexFastScrollRecyclerView;
        setAdapter(indexFastScrollRecyclerView.getAdapter());
        float f10 = this.setIndexbarWidth;
        float f11 = this.mDensity;
        this.mIndexbarWidth = f10 * f11;
        this.mIndexbarMargin = this.setIndexbarMargin * f11;
        this.mPreviewPadding = this.setPreviewPadding * f11;
    }

    private int convertTransparentValueToBackgroundAlpha(float f10) {
        return (int) (f10 * 255.0f);
    }

    private void fade(long j10) {
        this.mHandler.removeMessages(0);
        this.mHandler.sendEmptyMessageAtTime(1, SystemClock.uptimeMillis() + j10);
    }

    private int fallbackColorResForAttr(String str) {
        str.getClass();
        switch (str) {
            case "backgroundOffset2Weak":
                return R.color.pg_background_offset2_weak;
            case "surface1":
                return R.color.pg_surface_1;
            case "surface2":
                return R.color.pg_surface_2;
            case "backgroundNoticeWeak":
                return R.color.pg_background_notice_weak;
            case "textNeutralMedium":
                return R.color.pg_text_neutral_medium;
            case "textNeutralStrong":
                return R.color.pg_text_neutral_strong;
            case "overlayStrong":
                return R.color.pg_overlay_strong;
            case "backgroundPositiveWeak":
                return R.color.pg_background_positive_weak;
            case "textPrimaryMedium":
                return R.color.pg_text_primary_medium;
            case "borderOffset2Strong":
                return R.color.pg_border_offset2_strong;
            case "backgroundPrimaryStrong":
                return R.color.pg_background_primary_strong;
            case "backgroundOffset2Medium":
                return R.color.pg_background_offset2_medium;
            case "textUniversalLight":
                return R.color.pg_text_universal_light;
            default:
                return R.color.pg_text_neutral_strong;
        }
    }

    private int getSectionByPoint(float f10) {
        String[] strArr = this.mSections;
        if (strArr == null || strArr.length == 0) {
            return 0;
        }
        RectF rectF = this.mIndexbarRect;
        float f11 = rectF.top;
        if (f10 < this.mIndexbarMargin + f11) {
            return 0;
        }
        float fHeight = f11 + rectF.height();
        float f12 = this.mIndexbarMargin;
        if (f10 >= fHeight - f12) {
            return this.mSections.length - 1;
        }
        RectF rectF2 = this.mIndexbarRect;
        return (int) (((f10 - rectF2.top) - f12) / ((rectF2.height() - (this.mIndexbarMargin * 2.0f)) / 26.0f));
    }

    private int resolveColor(String str) {
        if (str != null && str.startsWith("?attr/")) {
            String strSubstring = str.substring(6);
            int identifier = this.mContext.getResources().getIdentifier(strSubstring, "attr", this.mContext.getPackageName());
            if (identifier == 0) {
                identifier = this.mContext.getResources().getIdentifier(strSubstring, "attr", "net.one97.paytm.design");
            }
            return identifier != 0 ? SafeColors.color(this.mContext, identifier, fallbackColorResForAttr(strSubstring)) : fc6oya3h.RFQ3AA8.eLbhX59K(this.mContext, R.color.pg_text_neutral_strong);
        }
        if (str != null && str.startsWith("@color/")) {
            int identifier2 = this.mContext.getResources().getIdentifier(str.substring(7), "color", this.mContext.getPackageName());
            if (identifier2 != 0) {
                return fc6oya3h.RFQ3AA8.eLbhX59K(this.mContext, identifier2);
            }
        }
        try {
            return Color.parseColor(str);
        } catch (IllegalArgumentException unused) {
            return fc6oya3h.RFQ3AA8.eLbhX59K(this.mContext, R.color.pg_text_neutral_strong);
        }
    }

    private void scrollToPosition() {
        try {
            int positionForSection = this.mIndexer.getPositionForSection(this.mCurrentSection);
            RecyclerView.VI3TfJlk layoutManager = this.mRecyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(positionForSection, 0);
            } else {
                layoutManager.scrollToPosition(positionForSection);
            }
        } catch (Exception unused) {
        }
    }

    public boolean contains(float f10, float f11) {
        RectF rectF = this.mIndexbarRect;
        if (f10 < rectF.left) {
            return false;
        }
        float f12 = rectF.top;
        return f11 >= f12 && f11 <= f12 + rectF.height();
    }

    public void draw(Canvas canvas) {
        int i10;
        if (this.setIndexBarVisibility.booleanValue()) {
            Paint paint = new Paint();
            paint.setColor(resolveColor(this.indexbarBackgroudColor));
            paint.setAlpha(this.indexbarBackgroudAlpha);
            paint.setAntiAlias(true);
            if (this.mIndexbarRect == null) {
                this.mIndexbarRect = new RectF();
            }
            RectF rectF = this.mIndexbarRect;
            int i11 = this.setIndexBarCornerRadius;
            float f10 = this.mDensity;
            canvas.drawRoundRect(rectF, i11 * f10, i11 * f10, paint);
            String[] strArr = this.mSections;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            if (this.previewVisibility && (i10 = this.mCurrentSection) >= 0 && i10 < strArr.length && strArr[i10] != "") {
                Paint paint2 = new Paint();
                paint2.setColor(resolveColor("?attr/textNeutralStrong"));
                paint2.setAlpha(96);
                paint2.setAntiAlias(true);
                paint2.setShadowLayer(3.0f, 0.0f, 0.0f, Color.argb(64, 0, 0, 0));
                Paint paint3 = new Paint();
                paint3.setColor(resolveColor("?attr/textUniversalLight"));
                paint3.setAntiAlias(true);
                paint3.setTextSize(this.mScaledDensity * 50.0f);
                paint3.setTypeface(this.setTypeface);
                float fMeasureText = paint3.measureText(this.mSections[this.mCurrentSection]);
                float fDescent = ((this.mPreviewPadding * 2.0f) + paint3.descent()) - paint3.ascent();
                int i12 = this.mListViewWidth;
                int i13 = this.mListViewHeight;
                RectF rectF2 = new RectF((i12 - fDescent) / 2.0f, (i13 - fDescent) / 2.0f, ((i12 - fDescent) / 2.0f) + fDescent, ((i13 - fDescent) / 2.0f) + fDescent);
                float f11 = this.mDensity;
                canvas.drawRoundRect(rectF2, f11 * 5.0f, f11 * 5.0f, paint2);
                canvas.drawText(this.mSections[this.mCurrentSection], (rectF2.left + ((fDescent - fMeasureText) / 2.0f)) - 1.0f, ((rectF2.top + this.mPreviewPadding) - paint3.ascent()) + 1.0f, paint3);
                fade(300L);
            }
            Paint paint4 = new Paint();
            paint4.setColor(resolveColor(this.indexbarTextColor));
            paint4.setAntiAlias(true);
            paint4.setTextSize(this.setIndexTextSize * this.mScaledDensity);
            paint4.setTypeface(this.setTypeface);
            float f12 = this.mCustomIndexbarHeight;
            float fHeight = f12 == 0.0f ? (this.mIndexbarRect.height() - (this.mIndexbarMargin * 2.0f)) / 26.0f : f12 * this.mScaledDensity;
            float fDescent2 = (fHeight - (paint4.descent() - paint4.ascent())) / 2.0f;
            for (int i14 = 0; i14 < this.mSections.length; i14++) {
                if (this.setSetIndexBarHighLateTextVisibility.booleanValue()) {
                    int i15 = this.mCurrentSection;
                    if (i15 <= -1 || i14 != i15) {
                        paint4.setTypeface(this.setTypeface);
                        paint4.setTextSize(this.setIndexTextSize * this.mScaledDensity);
                        paint4.setColor(resolveColor(this.indexbarTextColor));
                    } else {
                        paint4.setTypeface(Typeface.create(this.setTypeface, 1));
                        paint4.setTextSize((this.setIndexTextSize + 3) * this.mScaledDensity);
                        paint4.setColor(resolveColor(this.indexbarHighLateTextColor));
                    }
                    float fMeasureText2 = (this.mIndexbarWidth - paint4.measureText(this.mSections[i14])) / 2.0f;
                    String str = this.mSections[i14];
                    RectF rectF3 = this.mIndexbarRect;
                    canvas.drawText(str, rectF3.left + fMeasureText2, (((rectF3.top + this.mIndexbarMargin) + (i14 * fHeight)) + fDescent2) - paint4.ascent(), paint4);
                } else {
                    float fMeasureText3 = (this.mIndexbarWidth - paint4.measureText(this.mSections[i14])) / 2.0f;
                    String str2 = this.mSections[i14];
                    RectF rectF4 = this.mIndexbarRect;
                    canvas.drawText(str2, rectF4.left + fMeasureText3, (((rectF4.top + this.mIndexbarMargin) + (i14 * fHeight)) + fDescent2) - paint4.ascent(), paint4);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
    public void onChanged() {
        super.onChanged();
        this.mSections = (String[]) this.mIndexer.getSections();
    }

    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.mListViewWidth = i10;
        this.mListViewHeight = i11;
        float f10 = i10;
        float f11 = this.mIndexbarMargin;
        this.mIndexbarRect = new RectF((f10 - f11) - this.mIndexbarWidth, this.mIndexbarMarginTop, f10 - f11, i11 - f11);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && this.mIsIndexing) {
                    if (contains(motionEvent.getX(), motionEvent.getY())) {
                        int sectionByPoint = getSectionByPoint(motionEvent.getY());
                        this.mCurrentSection = sectionByPoint;
                        String[] strArr = this.mSections;
                        if (sectionByPoint > strArr.length - 1) {
                            this.mCurrentSection = strArr.length - 1;
                        }
                        scrollToPosition();
                    }
                    return true;
                }
            } else if (this.mIsIndexing) {
                this.mIsIndexing = false;
                this.mCurrentSection = -1;
            }
        } else if (this.mSections != null && contains(motionEvent.getX(), motionEvent.getY())) {
            this.mIsIndexing = true;
            int sectionByPoint2 = getSectionByPoint(motionEvent.getY());
            this.mCurrentSection = sectionByPoint2;
            String[] strArr2 = this.mSections;
            if (sectionByPoint2 > strArr2.length - 1) {
                this.mCurrentSection = strArr2.length - 1;
            }
            scrollToPosition();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdapter(RecyclerView.GU39Hcg gU39Hcg) {
        if (gU39Hcg instanceof SectionIndexer) {
            gU39Hcg.registerAdapterDataObserver(this);
            SectionIndexer sectionIndexer = (SectionIndexer) gU39Hcg;
            this.mIndexer = sectionIndexer;
            this.mSections = (String[]) sectionIndexer.getSections();
        }
    }

    public void setCustomIndexbarHeight(float f10) {
        this.mCustomIndexbarHeight = f10;
    }

    public void setIndexBarColor(String str) {
        this.indexbarBackgroudColor = str;
    }

    public void setIndexBarCornerRadius(int i10) {
        this.setIndexBarCornerRadius = i10;
    }

    public void setIndexBarHighLateTextColor(String str) {
        this.indexbarHighLateTextColor = str;
    }

    public void setIndexBarHighLateTextVisibility(boolean z10) {
        this.setSetIndexBarHighLateTextVisibility = Boolean.valueOf(z10);
    }

    public void setIndexBarTextColor(String str) {
        this.indexbarTextColor = str;
    }

    public void setIndexBarTransparentValue(float f10) {
        this.indexbarBackgroudAlpha = convertTransparentValueToBackgroundAlpha(f10);
    }

    public void setIndexBarVisibility(boolean z10) {
        this.setIndexBarVisibility = Boolean.valueOf(z10);
    }

    public void setIndexTextSize(int i10) {
        this.setIndexTextSize = i10;
    }

    public void setIndexbarMargin(float f10) {
        this.mIndexbarMargin = f10;
    }

    public void setIndexbarTopMargin(float f10) {
        this.mIndexbarMarginTop = f10;
    }

    public void setIndexbarWidth(float f10) {
        this.mIndexbarWidth = f10;
    }

    public void setPreviewPadding(int i10) {
        this.setPreviewPadding = i10;
    }

    public void setPreviewVisibility(boolean z10) {
        this.previewVisibility = z10;
    }

    public void setTypeface(Typeface typeface) {
        this.setTypeface = typeface;
    }
}
