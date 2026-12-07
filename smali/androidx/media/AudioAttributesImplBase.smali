###### Class androidx.media.AudioAttributesImplBase (androidx.media.AudioAttributesImplBase)
.class Landroidx/media/AudioAttributesImplBase;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media/AudioAttributesImpl;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media/AudioAttributesImplBase;->a:I

    .line 3
    iput v0, p0, Landroidx/media/AudioAttributesImplBase;->b:I

    .line 4
    iput v0, p0, Landroidx/media/AudioAttributesImplBase;->c:I

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/media/AudioAttributesImplBase;->d:I

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .registers 13

    .line 1
    instance-of v0, p1, Landroidx/media/AudioAttributesImplBase;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    .line 2
    :cond_6
    check-cast p1, Landroidx/media/AudioAttributesImplBase;

    .line 3
    iget v0, p0, Landroidx/media/AudioAttributesImplBase;->b:I

    .line 4
    iget v2, p1, Landroidx/media/AudioAttributesImplBase;->b:I

    const/4 v3, 0x1

    if-ne v0, v2, :cond_59

    .line 5
    iget v0, p0, Landroidx/media/AudioAttributesImplBase;->c:I

    .line 6
    iget v2, p1, Landroidx/media/AudioAttributesImplBase;->c:I

    .line 7
    iget v4, p1, Landroidx/media/AudioAttributesImplBase;->d:I

    const/4 v5, -0x1

    const/4 v6, 0x6

    const/4 v7, 0x7

    const/4 v8, 0x4

    if-eq v4, v5, :cond_1d

    move v8, v4

    goto :goto_41

    .line 8
    :cond_1d
    iget v5, p1, Landroidx/media/AudioAttributesImplBase;->a:I

    sget v9, Landroidx/media/AudioAttributesCompat;->b:I

    and-int/lit8 v9, v2, 0x1

    const/4 v10, 0x3

    if-ne v9, v3, :cond_28

    move v8, v7

    goto :goto_41

    :cond_28
    and-int/lit8 v9, v2, 0x4

    if-ne v9, v8, :cond_2e

    move v8, v6

    goto :goto_41

    :cond_2e
    packed-switch v5, :pswitch_data_5a

    :pswitch_31
    goto :goto_40

    :pswitch_32
    move v8, v3

    goto :goto_41

    :pswitch_34
    const/16 v8, 0xa

    goto :goto_41

    :pswitch_37
    const/4 v8, 0x2

    goto :goto_41

    :pswitch_39
    const/4 v8, 0x5

    goto :goto_41

    :pswitch_3b
    const/16 v8, 0x8

    goto :goto_41

    :pswitch_3e
    move v8, v1

    goto :goto_41

    :goto_40
    move v8, v10

    :goto_41
    :pswitch_41
    if-ne v8, v6, :cond_46

    or-int/lit8 v2, v2, 0x4

    goto :goto_4a

    :cond_46
    if-ne v8, v7, :cond_4a

    or-int/lit8 v2, v2, 0x1

    :cond_4a
    :goto_4a
    and-int/lit16 v2, v2, 0x111

    if-ne v0, v2, :cond_59

    .line 9
    iget v0, p0, Landroidx/media/AudioAttributesImplBase;->a:I

    .line 10
    iget p1, p1, Landroidx/media/AudioAttributesImplBase;->a:I

    if-ne v0, p1, :cond_59

    .line 11
    iget p1, p0, Landroidx/media/AudioAttributesImplBase;->d:I

    if-ne p1, v4, :cond_59

    move v1, v3

    :cond_59
    return v1

    :pswitch_data_5a
    .packed-switch 0x2
        :pswitch_3e
        :pswitch_3b
        :pswitch_41
        :pswitch_39
        :pswitch_37
        :pswitch_39
        :pswitch_39
        :pswitch_39
        :pswitch_39
        :pswitch_34
        :pswitch_31
        :pswitch_32
    .end packed-switch
.end method

.method public hashCode()I
    .registers 4

    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->b:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->c:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->a:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->d:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "AudioAttributesCompat:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2
    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->d:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1b

    const-string v1, " stream="

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->d:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " derived"

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1b
    const-string v1, " usage="

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->a:I

    .line 6
    sget v2, Landroidx/media/AudioAttributesCompat;->b:I

    packed-switch v1, :pswitch_data_8c

    .line 7
    :pswitch_27
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "unknown usage "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_68

    :pswitch_39
    const-string v1, "USAGE_ASSISTANT"

    goto :goto_68

    :pswitch_3c
    const-string v1, "USAGE_GAME"

    goto :goto_68

    :pswitch_3f
    const-string v1, "USAGE_ASSISTANCE_SONIFICATION"

    goto :goto_68

    :pswitch_42
    const-string v1, "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE"

    goto :goto_68

    :pswitch_45
    const-string v1, "USAGE_ASSISTANCE_ACCESSIBILITY"

    goto :goto_68

    :pswitch_48
    const-string v1, "USAGE_NOTIFICATION_EVENT"

    goto :goto_68

    :pswitch_4b
    const-string v1, "USAGE_NOTIFICATION_COMMUNICATION_DELAYED"

    goto :goto_68

    :pswitch_4e
    const-string v1, "USAGE_NOTIFICATION_COMMUNICATION_INSTANT"

    goto :goto_68

    :pswitch_51
    const-string v1, "USAGE_NOTIFICATION_COMMUNICATION_REQUEST"

    goto :goto_68

    :pswitch_54
    const-string v1, "USAGE_NOTIFICATION_RINGTONE"

    goto :goto_68

    :pswitch_57
    const-string v1, "USAGE_NOTIFICATION"

    goto :goto_68

    :pswitch_5a
    const-string v1, "USAGE_ALARM"

    goto :goto_68

    :pswitch_5d
    const-string v1, "USAGE_VOICE_COMMUNICATION_SIGNALLING"

    goto :goto_68

    :pswitch_60
    const-string v1, "USAGE_VOICE_COMMUNICATION"

    goto :goto_68

    :pswitch_63
    const-string v1, "USAGE_MEDIA"

    goto :goto_68

    :pswitch_66
    const-string v1, "USAGE_UNKNOWN"

    .line 8
    :goto_68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " content="

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->b:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " flags=0x"

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media/AudioAttributesImplBase;->c:I

    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_8c
    .packed-switch 0x0
        :pswitch_66
        :pswitch_63
        :pswitch_60
        :pswitch_5d
        :pswitch_5a
        :pswitch_57
        :pswitch_54
        :pswitch_51
        :pswitch_4e
        :pswitch_4b
        :pswitch_48
        :pswitch_45
        :pswitch_42
        :pswitch_3f
        :pswitch_3c
        :pswitch_27
        :pswitch_39
    .end packed-switch
.end method
