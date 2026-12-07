package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f43e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f44f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f45g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bitmap f46h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Uri f47i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f48j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f49k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f50l;

    public static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.j(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public MediaDescriptionCompat[] newArray(int i3) {
            return new MediaDescriptionCompat[i3];
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f42d = str;
        this.f43e = charSequence;
        this.f44f = charSequence2;
        this.f45g = charSequence3;
        this.f46h = bitmap;
        this.f47i = uri;
        this.f48j = bundle;
        this.f49k = uri2;
    }

    public static MediaDescriptionCompat j(Object obj) {
        Uri mediaUri;
        Bundle bundle;
        if (obj == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        String mediaId = mediaDescription.getMediaId();
        CharSequence title = mediaDescription.getTitle();
        CharSequence subtitle = mediaDescription.getSubtitle();
        CharSequence description = mediaDescription.getDescription();
        Bitmap iconBitmap = mediaDescription.getIconBitmap();
        Uri iconUri = mediaDescription.getIconUri();
        Bundle extras = mediaDescription.getExtras();
        if (extras != null) {
            MediaSessionCompat.a(extras);
            mediaUri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            mediaUri = null;
        }
        if (mediaUri == null) {
            bundle = extras;
        } else if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
            bundle = null;
        } else {
            extras.remove("android.support.v4.media.description.MEDIA_URI");
            extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = extras;
        }
        if (mediaUri == null) {
            mediaUri = mediaDescription.getMediaUri();
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
        mediaDescriptionCompat.f50l = obj;
        return mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f43e) + ", " + ((Object) this.f44f) + ", " + ((Object) this.f45g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        Object objBuild = this.f50l;
        if (objBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f42d);
            builder.setTitle(this.f43e);
            builder.setSubtitle(this.f44f);
            builder.setDescription(this.f45g);
            builder.setIconBitmap(this.f46h);
            builder.setIconUri(this.f47i);
            builder.setExtras(this.f48j);
            builder.setMediaUri(this.f49k);
            objBuild = builder.build();
            this.f50l = objBuild;
        }
        ((MediaDescription) objBuild).writeToParcel(parcel, i3);
    }
}
