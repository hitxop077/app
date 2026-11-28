package net.one97.storefront.utils;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.color.model.SFBorderColor;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007J(\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007J@\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0007J8\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0007J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0007J:\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0007¨\u0006("}, d2 = {"Lnet/one97/storefront/utils/SmartCard2XNTwoColumnGridCornerStyle;", "", "<init>", "()V", "cornerRadiiPxFromResources", "", "context", "Landroid/content/Context;", "itemIndex", "", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "cornerRadiiPx", "outerPx", "innerPx", "cornerRadiiPxForV3Item", "isLeftColumn", "", "positionInColumn", "leftCount", "rightCount", "_childViewType", "cornerRadiiPxForV3ItemFromResources", "childViewType", "applyGroupImageViewShape", "", "imageView", "Lcom/google/android/material/imageview/ShapeableImageView;", "radiiPx", "applyV3ItemDecoration", "accLlChild", "Landroidx/constraintlayout/widget/ConstraintLayout;", "groupImageView", "Landroid/view/View;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "radii", "itemBackground", "Lnet/one97/storefront/color/model/SFBgColor;", "itemBorder", "Lnet/one97/storefront/color/model/SFBorderColor;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCard2XNTwoColumnGridCornerStyle {
    public static final int $stable = 0;
    public static final SmartCard2XNTwoColumnGridCornerStyle INSTANCE = new SmartCard2XNTwoColumnGridCornerStyle();

    private SmartCard2XNTwoColumnGridCornerStyle() {
    }

    @JvmStatic
    public static final void applyGroupImageViewShape(ShapeableImageView imageView, float[] radiiPx) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(radiiPx, "radiiPx");
        if (radiiPx.length != 8) {
            return;
        }
        q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().egsKh(radiiPx[0]).sgXstV(radiiPx[2]).nyeBEo(radiiPx[4]).sMxPLer(radiiPx[6]).uTIfLNK0();
        Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
        imageView.setShapeAppearanceModel(sFMiYaUTIfLNK0);
    }

    @JvmStatic
    public static final void applyV3ItemDecoration(ConstraintLayout accLlChild, View groupImageView, CustomAction customAction, float[] radii, SFBgColor itemBackground, SFBorderColor itemBorder) {
        Intrinsics.checkNotNullParameter(accLlChild, "accLlChild");
        Intrinsics.checkNotNullParameter(groupImageView, "groupImageView");
        Intrinsics.checkNotNullParameter(radii, "radii");
        Intrinsics.checkNotNullParameter(itemBackground, "itemBackground");
        Intrinsics.checkNotNullParameter(itemBorder, "itemBorder");
        if (radii.length != 8) {
            return;
        }
        Context context = accLlChild.getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(radii);
        Intrinsics.checkNotNull(context);
        gradientDrawable.setColor(SFPaletteUtility.resolveColor$default(context, itemBackground, false, 4, null));
        gradientDrawable.setStroke(1, SFPaletteUtility.resolveColor$default(context, itemBorder, false, 4, null));
        accLlChild.setBackground(gradientDrawable);
        accLlChild.setForeground(WidgetUtil.INSTANCE.setCustomForegroundCornerRadiiPx(context, radii, customAction));
        ShapeableImageView shapeableImageView = groupImageView instanceof ShapeableImageView ? (ShapeableImageView) groupImageView : null;
        if (shapeableImageView != null) {
            applyGroupImageViewShape(shapeableImageView, radii);
        }
        groupImageView.setTag(R.id.tag_smart_card_2xn_corner_radii, radii);
    }

    @JvmStatic
    public static final float[] cornerRadiiPx(int outerPx, int innerPx, int itemIndex, int itemCount) {
        float f10 = outerPx;
        float f11 = innerPx;
        if (itemCount <= 0) {
            return new float[]{f11, f11, f11, f11, f11, f11, f11, f11};
        }
        if (itemIndex < 0 || itemIndex >= itemCount) {
            return new float[]{f11, f11, f11, f11, f11, f11, f11, f11};
        }
        if (itemCount == 1) {
            return new float[]{f10, f10, f10, f10, f10, f10, f10, f10};
        }
        int i10 = itemIndex % 2;
        int i11 = itemIndex / 2;
        boolean z10 = i11 == ((itemCount + 1) / 2) - 1;
        boolean z11 = i11 == 0;
        float f12 = (z11 && i10 == 0) ? f10 : f11;
        float f13 = (z11 && i10 == 1) ? f10 : f11;
        float f14 = (z10 && i10 == 1) ? f10 : f11;
        if (!z10 || i10 != 0) {
            f10 = f11;
        }
        return new float[]{f12, f12, f13, f13, f14, f14, f10, f10};
    }

    @JvmStatic
    public static final float[] cornerRadiiPxForV3Item(int outerPx, int innerPx, boolean isLeftColumn, int positionInColumn, int leftCount, int rightCount, int _childViewType) {
        float[] fArrCornerRadiiPx;
        final float f10 = outerPx;
        float f11 = innerPx;
        Function0 function0 = new Function0() { // from class: net.one97.storefront.utils.IvVqPzQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SmartCard2XNTwoColumnGridCornerStyle.cornerRadiiPxForV3Item$lambda$0(f10);
            }
        };
        if (leftCount < 0 || rightCount < 0) {
            fArrCornerRadiiPx = new float[]{f11, f11, f11, f11, f11, f11, f11, f11};
        } else {
            int i10 = leftCount + rightCount;
            if (i10 == 0) {
                fArrCornerRadiiPx = (float[]) function0.invoke();
            } else if (leftCount == rightCount && leftCount > 0) {
                fArrCornerRadiiPx = cornerRadiiPx(outerPx, innerPx, isLeftColumn ? positionInColumn * 2 : (positionInColumn * 2) + 1, i10);
            } else if (leftCount == 1) {
                if (isLeftColumn) {
                    fArrCornerRadiiPx = new float[]{f10, f10, f11, f11, f11, f11, f10, f10};
                } else if (rightCount <= 0) {
                    fArrCornerRadiiPx = (float[]) function0.invoke();
                } else if (rightCount == 1) {
                    fArrCornerRadiiPx = new float[]{f11, f11, f10, f10, f10, f10, f11, f11};
                } else if (positionInColumn == 0) {
                    fArrCornerRadiiPx = new float[]{f11, f11, f10, f10, f11, f11, f11, f11};
                } else {
                    fArrCornerRadiiPx = positionInColumn == rightCount + (-1) ? new float[]{f11, f11, f11, f11, f10, f10, f11, f11} : new float[]{f11, f11, f11, f11, f11, f11, f11, f11};
                }
            } else if (rightCount != 1 || isLeftColumn) {
                int iMax = Math.max(leftCount, rightCount);
                if (iMax == 0) {
                    fArrCornerRadiiPx = (float[]) function0.invoke();
                } else if (!isLeftColumn ? !(positionInColumn < 0 || positionInColumn >= rightCount) : !(positionInColumn < 0 || positionInColumn >= leftCount)) {
                    fArrCornerRadiiPx = (float[]) function0.invoke();
                } else {
                    fArrCornerRadiiPx = cornerRadiiPx(outerPx, innerPx, isLeftColumn ? positionInColumn * 2 : (positionInColumn * 2) + 1, iMax * 2);
                    if (leftCount < iMax && isLeftColumn && positionInColumn == leftCount - 1) {
                        fArrCornerRadiiPx = Arrays.copyOf(fArrCornerRadiiPx, fArrCornerRadiiPx.length);
                        Intrinsics.checkNotNullExpressionValue(fArrCornerRadiiPx, "copyOf(...)");
                        fArrCornerRadiiPx[6] = f10;
                        fArrCornerRadiiPx[7] = f10;
                    } else if (rightCount < iMax && !isLeftColumn && positionInColumn == rightCount - 1) {
                        fArrCornerRadiiPx = Arrays.copyOf(fArrCornerRadiiPx, fArrCornerRadiiPx.length);
                        Intrinsics.checkNotNullExpressionValue(fArrCornerRadiiPx, "copyOf(...)");
                        fArrCornerRadiiPx[4] = f10;
                        fArrCornerRadiiPx[5] = f10;
                    }
                }
            } else {
                fArrCornerRadiiPx = new float[]{f11, f11, f10, f10, f10, f10, f11, f11};
            }
        }
        Intrinsics.checkNotNull(fArrCornerRadiiPx);
        return fArrCornerRadiiPx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] cornerRadiiPxForV3Item$lambda$0(float f10) {
        return new float[]{f10, f10, f10, f10, f10, f10, f10, f10};
    }

    @JvmStatic
    public static final float[] cornerRadiiPxForV3ItemFromResources(Context context, boolean isLeftColumn, int positionInColumn, int leftCount, int rightCount, int childViewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        return cornerRadiiPxForV3Item(context.getResources().getDimensionPixelSize(R.dimen.card_2xn_corner_outer), context.getResources().getDimensionPixelSize(R.dimen.card_2xn_corner_inner), isLeftColumn, positionInColumn, leftCount, rightCount, childViewType);
    }

    @JvmStatic
    public static final float[] cornerRadiiPxFromResources(Context context, int itemIndex, int itemCount) {
        Intrinsics.checkNotNullParameter(context, "context");
        return cornerRadiiPx(context.getResources().getDimensionPixelSize(R.dimen.card_2xn_corner_outer), context.getResources().getDimensionPixelSize(R.dimen.card_2xn_corner_inner), itemIndex, itemCount);
    }
}
