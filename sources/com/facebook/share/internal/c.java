package com.facebook.share.internal;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.x;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareOpenGraphContent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebDialogParameters.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static Bundle a(ShareLinkContent shareLinkContent) {
        Bundle bundleC = c(shareLinkContent);
        x.b0(bundleC, "href", shareLinkContent.a());
        x.a0(bundleC, "quote", shareLinkContent.d());
        return bundleC;
    }

    public static Bundle b(ShareOpenGraphContent shareOpenGraphContent) {
        Bundle bundleC = c(shareOpenGraphContent);
        x.a0(bundleC, "action_type", shareOpenGraphContent.d().e());
        try {
            JSONObject jSONObjectE = b.e(b.f(shareOpenGraphContent), false);
            if (jSONObjectE != null) {
                x.a0(bundleC, "action_properties", jSONObjectE.toString());
            }
            return bundleC;
        } catch (JSONException e2) {
            throw new FacebookException("Unable to serialize the ShareOpenGraphContent to JSON", e2);
        }
    }

    public static Bundle c(ShareContent shareContent) {
        Bundle bundle = new Bundle();
        ShareHashtag shareHashtagB = shareContent.b();
        if (shareHashtagB != null) {
            x.a0(bundle, "hashtag", shareHashtagB.a());
        }
        return bundle;
    }
}
