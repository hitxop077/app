package net.one97.storefront.view.viewholder;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.ItemButton3xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/view/viewholder/Button3xnItemViewHolder;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "binding", "Lnet/one97/storefront/databinding/ItemButton3xnBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemButton3xnBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "bindItem", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "setTextWithImageSpan", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Button3xnItemViewHolder extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final ItemButton3xnBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Button3xnItemViewHolder(ItemButton3xnBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item item, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.bindItem(item, position);
        this.binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eLbhX59K, item);
        this.binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.zDWsfFRp, Integer.valueOf(position));
        this.binding.setHandler(this);
        this.binding.executePendingBindings();
        setTextWithImageSpan(item);
        handleGAImpression(item, position);
    }

    public final void setTextWithImageSpan(final Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = this.binding.text;
        String str = item.getmName();
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        com.bumptech.glide.RFQ3AA8.oyaOvpOs(getContext()).aXYSYCVY().xAepMXB(item.getmImageUrl()).o2Yc6s8(new as0iydu.RFQ3AA8() { // from class: net.one97.storefront.view.viewholder.Button3xnItemViewHolder.setTextWithImageSpan.1
            @Override // as0iydu.RFQ3AA8, as0iydu.JQAVH
            public void onLoadFailed(Drawable errorDrawable) {
                super.onLoadFailed(errorDrawable);
                this.binding.text.setText(item.getmName());
            }

            @Override // as0iydu.JQAVH
            public void onResourceReady(Bitmap resource, tef9i2.XbU7b transition) {
                String str2;
                Intrinsics.checkNotNullParameter(resource, "resource");
                String str3 = item.getmName();
                if (str3 == null || str3.length() == 0) {
                    str2 = "   ";
                } else {
                    str2 = ": " + item.getmName();
                }
                SpannableString spannableString = new SpannableString(str2);
                Resources resources = SFArtifact.getInstance().getContext().getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, resource);
                int lineHeight = this.binding.text.getLineHeight();
                bitmapDrawable.setBounds(0, 0, lineHeight, lineHeight);
                ImageSpan imageSpan = new ImageSpan(bitmapDrawable);
                String str4 = item.getmName();
                int i10 = (str4 == null || str4.length() == 0) ? 1 : 0;
                String str5 = item.getmName();
                spannableString.setSpan(imageSpan, i10, (str5 == null || str5.length() == 0) ? 2 : 1, 33);
                this.binding.text.setText(spannableString);
            }

            @Override // as0iydu.JQAVH
            public void onLoadCleared(Drawable placeholder) {
            }
        });
    }
}
