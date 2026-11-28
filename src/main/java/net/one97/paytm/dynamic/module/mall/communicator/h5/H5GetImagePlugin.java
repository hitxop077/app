package net.one97.paytm.dynamic.module.mall.communicator.h5;

import Fi.RFQ3AA8;
import android.app.Activity;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.PermissionUtil;
import net.one97.paytm.landingpage.utils.croptool.CropImage;
import net.one97.paytm.landingpage.utils.croptool.CropImageView;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5GetImagePlugin extends AAnYcst {
    public H5GetImagePlugin() {
        super(CJRConstants.KEY_ACTION_GET_IMAGE_EVENTS);
    }

    private void openCropImageActivity(Activity activity) {
        if (PermissionUtil.isVersionMarshmallowAndAbove() && PermissionUtil.checkReadExternalStorage(activity) && PermissionUtil.checkCameraPermission(activity)) {
            CropImage.eszJ2B0a(null).zDWsfFRp(CropImageView.LNd998w.ON).ivfTYNl(activity, true, true);
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event h5Event, RFQ3AA8 rfq3aa8) {
        if (h5Event != null) {
            try {
                if (h5Event.getActivity() != null) {
                    openCropImageActivity(h5Event.getActivity());
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        MallSendGTMTag.sendPluginCustomPulse("H5GetImagePlugin", (h5Event == null || h5Event.getParams() == null || !h5Event.getParams().has("action")) ? "" : h5Event.getParams().optString("action"));
        return super.handleEvent(h5Event, rfq3aa8);
    }
}
