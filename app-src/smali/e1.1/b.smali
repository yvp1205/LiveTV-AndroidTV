.class public Le1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll1/b;
.implements Ll1/o;
.implements Lq0/d;


# instance fields
.field public final synthetic j:I

.field public k:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x1a

    iput v0, p0, Le1/b;->j:I

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    new-instance v0, LM/d;

    invoke-direct {v0}, LM/d;-><init>()V

    iput-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lc1/b;I)V
    .locals 3

    iput p2, p0, Le1/b;->j:I

    packed-switch p2, :pswitch_data_0

    .line 2
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p2, Le1/b;

    const/4 v0, 0x5

    invoke-direct {p2, p0, v0}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 4
    new-instance v0, Ll1/i;

    const-string v1, "flutter/mousecursor"

    sget-object v2, Ll1/s;->a:Ll1/s;

    invoke-direct {v0, p1, v1, v2}, Ll1/i;-><init>(Ll1/f;Ljava/lang/String;Ll1/p;)V

    .line 5
    invoke-virtual {v0, p2}, Ll1/i;->b(Ll1/o;)V

    return-void

    .line 6
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p2, Le1/b;

    const/16 v0, 0x10

    invoke-direct {p2, p0, v0}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 8
    new-instance v0, Ll1/i;

    const-string v1, "flutter/spellcheck"

    sget-object v2, Ll1/s;->a:Ll1/s;

    invoke-direct {v0, p1, v1, v2}, Ll1/i;-><init>(Ll1/f;Ljava/lang/String;Ll1/p;)V

    .line 9
    invoke-virtual {v0, p2}, Ll1/i;->b(Ll1/o;)V

    return-void

    .line 10
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance p2, Le1/b;

    const/16 v0, 0xe

    invoke-direct {p2, p0, v0}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 12
    new-instance v0, Ll1/i;

    const-string v1, "flutter/sensitivecontent"

    sget-object v2, Ll1/s;->a:Ll1/s;

    invoke-direct {v0, p1, v1, v2}, Ll1/i;-><init>(Ll1/f;Ljava/lang/String;Ll1/p;)V

    .line 13
    invoke-virtual {v0, p2}, Ll1/i;->b(Ll1/o;)V

    return-void

    .line 14
    :pswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    new-instance p2, Le1/b;

    const/16 v0, 0xc

    invoke-direct {p2, p0, v0}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 16
    new-instance v0, Ll1/i;

    const-string v1, "flutter/scribe"

    sget-object v2, Ll1/l;->a:Ll1/l;

    invoke-direct {v0, p1, v1, v2}, Ll1/i;-><init>(Ll1/f;Ljava/lang/String;Ll1/p;)V

    .line 17
    invoke-virtual {v0, p2}, Ll1/i;->b(Ll1/o;)V

    return-void

    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Le1/b;->j:I

    iput-object p1, p0, Le1/b;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;I[B)V
    .locals 0

    const/16 p2, 0x17

    iput p2, p0, Le1/b;->j:I

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    iput-object p1, p0, Le1/b;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ll1/f;)V
    .locals 4

    const/4 v0, 0x3

    iput v0, p0, Le1/b;->j:I

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    new-instance v0, LC/d;

    invoke-direct {v0, p0}, LC/d;-><init>(Le1/b;)V

    .line 29
    new-instance v1, Ll1/i;

    const-string v2, "flutter/keyboard"

    sget-object v3, Ll1/s;->a:Ll1/s;

    invoke-direct {v1, p1, v2, v3}, Ll1/i;-><init>(Ll1/f;Ljava/lang/String;Ll1/p;)V

    .line 30
    invoke-virtual {v1, v0}, Ll1/i;->b(Ll1/o;)V

    return-void
.end method

.method public constructor <init>(Lo/c;)V
    .locals 2

    const/16 v0, 0x19

    iput v0, p0, Le1/b;->j:I

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance v0, Landroid/media/AudioAttributes$Builder;

    invoke-direct {v0}, Landroid/media/AudioAttributes$Builder;-><init>()V

    iget p1, p1, Lo/c;->a:I

    .line 20
    invoke-virtual {v0, p1}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object p1

    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroid/media/AudioAttributes$Builder;->setFlags(I)Landroid/media/AudioAttributes$Builder;

    move-result-object p1

    const/4 v0, 0x1

    .line 22
    invoke-virtual {p1, v0}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object p1

    .line 23
    sget v0, Lr/w;->a:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    .line 24
    invoke-static {p1}, Lio/flutter/plugin/platform/o;->i(Landroid/media/AudioAttributes$Builder;)V

    :cond_0
    const/16 v1, 0x20

    if-lt v0, v1, :cond_1

    .line 25
    invoke-static {p1}, LO/k;->c(Landroid/media/AudioAttributes$Builder;)V

    .line 26
    :cond_1
    invoke-virtual {p1}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object p1

    iput-object p1, p0, Le1/b;->k:Ljava/lang/Object;

    return-void
.end method

.method public static c(Le1/b;I)I
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    if-eq p1, p0, :cond_1

    .line 5
    .line 6
    const/4 p0, 0x2

    .line 7
    if-ne p1, p0, :cond_0

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v1, "contentSensitivityIndex "

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, " not known to the SensitiveContentChannel."

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    return p0

    .line 36
    :cond_2
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public static n(I)Z
    .locals 1

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    if-gt v0, p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x39

    .line 6
    .line 7
    if-le p0, v0, :cond_2

    .line 8
    .line 9
    :cond_0
    const/16 v0, 0x23

    .line 10
    .line 11
    if-eq p0, v0, :cond_2

    .line 12
    .line 13
    const/16 v0, 0x2a

    .line 14
    .line 15
    if-ne p0, v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method private final o(Ll1/n;Lk1/k;)V
    .locals 9

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    const-string v1, "No such clipboard content format: "

    .line 4
    .line 5
    iget-object v2, p0, Le1/b;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, LC/d;

    .line 8
    .line 9
    iget-object v3, v2, LC/d;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_a

    .line 16
    .line 17
    :cond_0
    iget-object v3, p1, Ll1/n;->j:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v3, Ljava/lang/String;

    .line 20
    .line 21
    iget-object p1, p1, Ll1/n;->k:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    :try_start_0
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    const/4 v6, 0x1

    .line 29
    const/4 v7, 0x0

    .line 30
    sparse-switch v5, :sswitch_data_0

    .line 31
    .line 32
    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :sswitch_0
    const-string v5, "SystemChrome.setPreferredOrientations"

    .line 36
    .line 37
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const/4 v3, 0x2

    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :catch_0
    move-exception p1

    .line 47
    goto/16 :goto_9

    .line 48
    .line 49
    :sswitch_1
    const-string v5, "SystemChrome.setEnabledSystemUIOverlays"

    .line 50
    .line 51
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    const/4 v3, 0x4

    .line 58
    goto/16 :goto_1

    .line 59
    .line 60
    :sswitch_2
    const-string v5, "Clipboard.getData"

    .line 61
    .line 62
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_1

    .line 67
    .line 68
    const/16 v3, 0xb

    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :sswitch_3
    const-string v5, "SystemChrome.setSystemUIOverlayStyle"

    .line 73
    .line 74
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_1

    .line 79
    .line 80
    const/16 v3, 0x8

    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :sswitch_4
    const-string v5, "SystemChrome.setEnabledSystemUIMode"

    .line 85
    .line 86
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_1

    .line 91
    .line 92
    const/4 v3, 0x5

    .line 93
    goto/16 :goto_1

    .line 94
    .line 95
    :sswitch_5
    const-string v5, "Clipboard.hasStrings"

    .line 96
    .line 97
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_1

    .line 102
    .line 103
    const/16 v3, 0xd

    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :sswitch_6
    const-string v5, "SystemChrome.restoreSystemUIOverlays"

    .line 108
    .line 109
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_1

    .line 114
    .line 115
    const/4 v3, 0x7

    .line 116
    goto :goto_1

    .line 117
    :sswitch_7
    const-string v5, "SystemSound.play"

    .line 118
    .line 119
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-eqz v3, :cond_1

    .line 124
    .line 125
    move v3, v7

    .line 126
    goto :goto_1

    .line 127
    :sswitch_8
    const-string v5, "HapticFeedback.vibrate"

    .line 128
    .line 129
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-eqz v3, :cond_1

    .line 134
    .line 135
    move v3, v6

    .line 136
    goto :goto_1

    .line 137
    :sswitch_9
    const-string v5, "SystemChrome.setApplicationSwitcherDescription"

    .line 138
    .line 139
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-eqz v3, :cond_1

    .line 144
    .line 145
    const/4 v3, 0x3

    .line 146
    goto :goto_1

    .line 147
    :sswitch_a
    const-string v5, "SystemChrome.setSystemUIChangeListener"

    .line 148
    .line 149
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_1

    .line 154
    .line 155
    const/4 v3, 0x6

    .line 156
    goto :goto_1

    .line 157
    :sswitch_b
    const-string v5, "Clipboard.setData"

    .line 158
    .line 159
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-eqz v3, :cond_1

    .line 164
    .line 165
    const/16 v3, 0xc

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :sswitch_c
    const-string v5, "SystemNavigator.pop"

    .line 169
    .line 170
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-eqz v3, :cond_1

    .line 175
    .line 176
    const/16 v3, 0xa

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :sswitch_d
    const-string v5, "Share.invoke"

    .line 180
    .line 181
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-eqz v3, :cond_1

    .line 186
    .line 187
    const/16 v3, 0xe

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :sswitch_e
    const-string v5, "SystemNavigator.setFrameworkHandlesBack"

    .line 191
    .line 192
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v3
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 196
    if-eqz v3, :cond_1

    .line 197
    .line 198
    const/16 v3, 0x9

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_1
    :goto_0
    const/4 v3, -0x1

    .line 202
    :goto_1
    const-string v5, "text"

    .line 203
    .line 204
    const-string v8, "clipboard"

    .line 205
    .line 206
    packed-switch v3, :pswitch_data_0

    .line 207
    .line 208
    .line 209
    :try_start_1
    invoke-virtual {p2}, Lk1/k;->b()V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_a

    .line 213
    .line 214
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 215
    .line 216
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 219
    .line 220
    iget-object v1, v1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v1, LE/d;

    .line 223
    .line 224
    new-instance v2, Landroid/content/Intent;

    .line 225
    .line 226
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 227
    .line 228
    .line 229
    const-string v3, "android.intent.action.SEND"

    .line 230
    .line 231
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 232
    .line 233
    .line 234
    const-string v3, "text/plain"

    .line 235
    .line 236
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 237
    .line 238
    .line 239
    const-string v3, "android.intent.extra.TEXT"

    .line 240
    .line 241
    invoke-virtual {v2, v3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 242
    .line 243
    .line 244
    iget-object p1, v1, LE/d;->l:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast p1, Landroid/app/Activity;

    .line 247
    .line 248
    invoke-static {v2, v4}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {p1, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    goto/16 :goto_a

    .line 259
    .line 260
    :pswitch_1
    iget-object p1, v2, LC/d;->l:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast p1, Lio/flutter/plugin/platform/n;

    .line 263
    .line 264
    iget-object p1, p1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast p1, LE/d;

    .line 267
    .line 268
    iget-object p1, p1, LE/d;->l:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast p1, Landroid/app/Activity;

    .line 271
    .line 272
    invoke-virtual {p1, v8}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    check-cast p1, Landroid/content/ClipboardManager;

    .line 277
    .line 278
    invoke-virtual {p1}, Landroid/content/ClipboardManager;->hasPrimaryClip()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-nez v1, :cond_2

    .line 283
    .line 284
    goto :goto_2

    .line 285
    :cond_2
    invoke-virtual {p1}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    if-nez p1, :cond_3

    .line 290
    .line 291
    goto :goto_2

    .line 292
    :cond_3
    const-string v1, "text/*"

    .line 293
    .line 294
    invoke-virtual {p1, v1}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 295
    .line 296
    .line 297
    move-result v7

    .line 298
    :goto_2
    new-instance p1, Lorg/json/JSONObject;

    .line 299
    .line 300
    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    .line 301
    .line 302
    .line 303
    const-string v1, "value"

    .line 304
    .line 305
    invoke-virtual {p1, v1, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 306
    .line 307
    .line 308
    invoke-virtual {p2, p1}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    goto/16 :goto_a

    .line 312
    .line 313
    :pswitch_2
    check-cast p1, Lorg/json/JSONObject;

    .line 314
    .line 315
    invoke-virtual {p1, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 322
    .line 323
    iget-object v1, v1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v1, LE/d;

    .line 326
    .line 327
    iget-object v1, v1, LE/d;->l:Ljava/lang/Object;

    .line 328
    .line 329
    check-cast v1, Landroid/app/Activity;

    .line 330
    .line 331
    invoke-virtual {v1, v8}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    check-cast v1, Landroid/content/ClipboardManager;

    .line 336
    .line 337
    const-string v2, "text label?"

    .line 338
    .line 339
    invoke-static {v2, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    invoke-virtual {v1, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    goto/16 :goto_a

    .line 350
    .line 351
    :pswitch_3
    check-cast p1, Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 352
    .line 353
    if-eqz p1, :cond_4

    .line 354
    .line 355
    :try_start_2
    invoke-static {p1}, Lk1/d;->a(Ljava/lang/String;)Lk1/d;

    .line 356
    .line 357
    .line 358
    move-result-object p1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 359
    goto :goto_3

    .line 360
    :catch_1
    :try_start_3
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    :cond_4
    move-object p1, v4

    .line 368
    :goto_3
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 369
    .line 370
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 371
    .line 372
    invoke-virtual {v1, p1}, Lio/flutter/plugin/platform/n;->c(Lk1/d;)Ljava/lang/CharSequence;

    .line 373
    .line 374
    .line 375
    move-result-object p1

    .line 376
    if-eqz p1, :cond_5

    .line 377
    .line 378
    new-instance v1, Lorg/json/JSONObject;

    .line 379
    .line 380
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v1, v5, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 384
    .line 385
    .line 386
    invoke-virtual {p2, v1}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    goto/16 :goto_a

    .line 390
    .line 391
    :cond_5
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    goto/16 :goto_a

    .line 395
    .line 396
    :pswitch_4
    iget-object p1, v2, LC/d;->l:Ljava/lang/Object;

    .line 397
    .line 398
    check-cast p1, Lio/flutter/plugin/platform/n;

    .line 399
    .line 400
    iget-object p1, p1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 401
    .line 402
    check-cast p1, LE/d;

    .line 403
    .line 404
    iget-object p1, p1, LE/d;->l:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast p1, Landroid/app/Activity;

    .line 407
    .line 408
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 409
    .line 410
    .line 411
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    goto/16 :goto_a

    .line 415
    .line 416
    :pswitch_5
    check-cast p1, Ljava/lang/Boolean;

    .line 417
    .line 418
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 419
    .line 420
    .line 421
    move-result p1

    .line 422
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 425
    .line 426
    iget-object v1, v1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v1, LE/d;

    .line 429
    .line 430
    iget-object v1, v1, LE/d;->n:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v1, La1/h;

    .line 433
    .line 434
    if-eqz v1, :cond_6

    .line 435
    .line 436
    check-cast v1, La1/e;

    .line 437
    .line 438
    invoke-virtual {v1, p1}, La1/e;->h(Z)V

    .line 439
    .line 440
    .line 441
    :cond_6
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0

    .line 442
    .line 443
    .line 444
    goto/16 :goto_a

    .line 445
    .line 446
    :pswitch_6
    :try_start_4
    check-cast p1, Lorg/json/JSONObject;

    .line 447
    .line 448
    invoke-static {v2, p1}, LC/d;->S(LC/d;Lorg/json/JSONObject;)Lk1/e;

    .line 449
    .line 450
    .line 451
    move-result-object p1

    .line 452
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 453
    .line 454
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 455
    .line 456
    iget-object v1, v1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 457
    .line 458
    check-cast v1, LE/d;

    .line 459
    .line 460
    invoke-virtual {v1, p1}, LE/d;->i(Lk1/e;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/NoSuchFieldException; {:try_start_4 .. :try_end_4} :catch_2

    .line 464
    .line 465
    .line 466
    goto/16 :goto_a

    .line 467
    .line 468
    :catch_2
    move-exception p1

    .line 469
    goto :goto_4

    .line 470
    :catch_3
    move-exception p1

    .line 471
    :goto_4
    :try_start_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 476
    .line 477
    .line 478
    goto/16 :goto_a

    .line 479
    .line 480
    :pswitch_7
    iget-object p1, v2, LC/d;->l:Ljava/lang/Object;

    .line 481
    .line 482
    check-cast p1, Lio/flutter/plugin/platform/n;

    .line 483
    .line 484
    iget-object p1, p1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 485
    .line 486
    check-cast p1, LE/d;

    .line 487
    .line 488
    invoke-virtual {p1}, LE/d;->j()V

    .line 489
    .line 490
    .line 491
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    goto/16 :goto_a

    .line 495
    .line 496
    :pswitch_8
    iget-object p1, v2, LC/d;->l:Ljava/lang/Object;

    .line 497
    .line 498
    check-cast p1, Lio/flutter/plugin/platform/n;

    .line 499
    .line 500
    iget-object p1, p1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast p1, LE/d;

    .line 503
    .line 504
    iget-object v1, p1, LE/d;->l:Ljava/lang/Object;

    .line 505
    .line 506
    check-cast v1, Landroid/app/Activity;

    .line 507
    .line 508
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 513
    .line 514
    .line 515
    move-result-object v1

    .line 516
    new-instance v2, Lio/flutter/plugin/platform/f;

    .line 517
    .line 518
    invoke-direct {v2, p1, v1}, Lio/flutter/plugin/platform/f;-><init>(LE/d;Landroid/view/View;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnSystemUiVisibilityChangeListener(Landroid/view/View$OnSystemUiVisibilityChangeListener;)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_0

    .line 525
    .line 526
    .line 527
    goto/16 :goto_a

    .line 528
    .line 529
    :pswitch_9
    :try_start_6
    check-cast p1, Ljava/lang/String;

    .line 530
    .line 531
    invoke-static {v2, p1}, LC/d;->R(LC/d;Ljava/lang/String;)I

    .line 532
    .line 533
    .line 534
    move-result p1

    .line 535
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 536
    .line 537
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 538
    .line 539
    invoke-virtual {v1, p1}, Lio/flutter/plugin/platform/n;->e(I)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/lang/NoSuchFieldException; {:try_start_6 .. :try_end_6} :catch_4

    .line 543
    .line 544
    .line 545
    goto/16 :goto_a

    .line 546
    .line 547
    :catch_4
    move-exception p1

    .line 548
    goto :goto_5

    .line 549
    :catch_5
    move-exception p1

    .line 550
    :goto_5
    :try_start_7
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object p1

    .line 554
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_7
    .catch Lorg/json/JSONException; {:try_start_7 .. :try_end_7} :catch_0

    .line 555
    .line 556
    .line 557
    goto/16 :goto_a

    .line 558
    .line 559
    :pswitch_a
    :try_start_8
    check-cast p1, Lorg/json/JSONArray;

    .line 560
    .line 561
    invoke-static {v2, p1}, LC/d;->Q(LC/d;Lorg/json/JSONArray;)Ljava/util/ArrayList;

    .line 562
    .line 563
    .line 564
    move-result-object p1

    .line 565
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 566
    .line 567
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 568
    .line 569
    invoke-virtual {v1, p1}, Lio/flutter/plugin/platform/n;->d(Ljava/util/ArrayList;)V

    .line 570
    .line 571
    .line 572
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_7
    .catch Ljava/lang/NoSuchFieldException; {:try_start_8 .. :try_end_8} :catch_6

    .line 573
    .line 574
    .line 575
    goto/16 :goto_a

    .line 576
    .line 577
    :catch_6
    move-exception p1

    .line 578
    goto :goto_6

    .line 579
    :catch_7
    move-exception p1

    .line 580
    :goto_6
    :try_start_9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object p1

    .line 584
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_9
    .catch Lorg/json/JSONException; {:try_start_9 .. :try_end_9} :catch_0

    .line 585
    .line 586
    .line 587
    goto/16 :goto_a

    .line 588
    .line 589
    :pswitch_b
    :try_start_a
    check-cast p1, Lorg/json/JSONObject;

    .line 590
    .line 591
    const-string v1, "primaryColor"

    .line 592
    .line 593
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 594
    .line 595
    .line 596
    move-result v1

    .line 597
    if-eqz v1, :cond_7

    .line 598
    .line 599
    const/high16 v3, -0x1000000

    .line 600
    .line 601
    or-int/2addr v1, v3

    .line 602
    :cond_7
    const-string v3, "label"

    .line 603
    .line 604
    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object p1

    .line 608
    iget-object v2, v2, LC/d;->l:Ljava/lang/Object;

    .line 609
    .line 610
    check-cast v2, Lio/flutter/plugin/platform/n;

    .line 611
    .line 612
    iget-object v2, v2, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 613
    .line 614
    check-cast v2, LE/d;

    .line 615
    .line 616
    iget-object v2, v2, LE/d;->l:Ljava/lang/Object;

    .line 617
    .line 618
    check-cast v2, Landroid/app/Activity;

    .line 619
    .line 620
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 621
    .line 622
    const/16 v5, 0x1c

    .line 623
    .line 624
    if-ge v3, v5, :cond_8

    .line 625
    .line 626
    new-instance v3, Landroid/app/ActivityManager$TaskDescription;

    .line 627
    .line 628
    invoke-direct {v3, p1, v4, v1}, Landroid/app/ActivityManager$TaskDescription;-><init>(Ljava/lang/String;Landroid/graphics/Bitmap;I)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v2, v3}, Landroid/app/Activity;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    .line 632
    .line 633
    .line 634
    goto :goto_7

    .line 635
    :cond_8
    new-instance v3, Landroid/app/ActivityManager$TaskDescription;

    .line 636
    .line 637
    invoke-static {p1, v1}, LK0/o;->c(Ljava/lang/String;I)Landroid/app/ActivityManager$TaskDescription;

    .line 638
    .line 639
    .line 640
    move-result-object p1

    .line 641
    invoke-virtual {v2, p1}, Landroid/app/Activity;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    .line 642
    .line 643
    .line 644
    :goto_7
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_a
    .catch Lorg/json/JSONException; {:try_start_a .. :try_end_a} :catch_8

    .line 645
    .line 646
    .line 647
    goto/16 :goto_a

    .line 648
    .line 649
    :catch_8
    move-exception p1

    .line 650
    :try_start_b
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object p1

    .line 654
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_b
    .catch Lorg/json/JSONException; {:try_start_b .. :try_end_b} :catch_0

    .line 655
    .line 656
    .line 657
    goto/16 :goto_a

    .line 658
    .line 659
    :pswitch_c
    :try_start_c
    check-cast p1, Lorg/json/JSONArray;

    .line 660
    .line 661
    invoke-static {v2, p1}, LC/d;->P(LC/d;Lorg/json/JSONArray;)I

    .line 662
    .line 663
    .line 664
    move-result p1

    .line 665
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 666
    .line 667
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 668
    .line 669
    iget-object v1, v1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 670
    .line 671
    check-cast v1, LE/d;

    .line 672
    .line 673
    iget-object v1, v1, LE/d;->l:Ljava/lang/Object;

    .line 674
    .line 675
    check-cast v1, Landroid/app/Activity;

    .line 676
    .line 677
    invoke-virtual {v1, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_c
    .catch Lorg/json/JSONException; {:try_start_c .. :try_end_c} :catch_a
    .catch Ljava/lang/NoSuchFieldException; {:try_start_c .. :try_end_c} :catch_9

    .line 681
    .line 682
    .line 683
    goto :goto_a

    .line 684
    :catch_9
    move-exception p1

    .line 685
    goto :goto_8

    .line 686
    :catch_a
    move-exception p1

    .line 687
    :goto_8
    :try_start_d
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object p1

    .line 691
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_d
    .catch Lorg/json/JSONException; {:try_start_d .. :try_end_d} :catch_0

    .line 692
    .line 693
    .line 694
    goto :goto_a

    .line 695
    :pswitch_d
    :try_start_e
    check-cast p1, Ljava/lang/String;

    .line 696
    .line 697
    invoke-static {p1}, LB/z;->c(Ljava/lang/String;)I

    .line 698
    .line 699
    .line 700
    move-result p1

    .line 701
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 702
    .line 703
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 704
    .line 705
    invoke-virtual {v1, p1}, Lio/flutter/plugin/platform/n;->f(I)V

    .line 706
    .line 707
    .line 708
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_e
    .catch Ljava/lang/NoSuchFieldException; {:try_start_e .. :try_end_e} :catch_b
    .catch Lorg/json/JSONException; {:try_start_e .. :try_end_e} :catch_0

    .line 709
    .line 710
    .line 711
    goto :goto_a

    .line 712
    :catch_b
    move-exception p1

    .line 713
    :try_start_f
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object p1

    .line 717
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_f
    .catch Lorg/json/JSONException; {:try_start_f .. :try_end_f} :catch_0

    .line 718
    .line 719
    .line 720
    goto :goto_a

    .line 721
    :pswitch_e
    :try_start_10
    check-cast p1, Ljava/lang/String;

    .line 722
    .line 723
    invoke-static {p1}, LB/z;->d(Ljava/lang/String;)I

    .line 724
    .line 725
    .line 726
    move-result p1

    .line 727
    iget-object v1, v2, LC/d;->l:Ljava/lang/Object;

    .line 728
    .line 729
    check-cast v1, Lio/flutter/plugin/platform/n;

    .line 730
    .line 731
    iget-object v1, v1, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    .line 732
    .line 733
    check-cast v1, LE/d;

    .line 734
    .line 735
    if-ne p1, v6, :cond_9

    .line 736
    .line 737
    iget-object p1, v1, LE/d;->l:Ljava/lang/Object;

    .line 738
    .line 739
    check-cast p1, Landroid/app/Activity;

    .line 740
    .line 741
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 742
    .line 743
    .line 744
    move-result-object p1

    .line 745
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 746
    .line 747
    .line 748
    move-result-object p1

    .line 749
    invoke-virtual {p1, v7}, Landroid/view/View;->playSoundEffect(I)V

    .line 750
    .line 751
    .line 752
    :cond_9
    invoke-virtual {p2, v4}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_10
    .catch Ljava/lang/NoSuchFieldException; {:try_start_10 .. :try_end_10} :catch_c
    .catch Lorg/json/JSONException; {:try_start_10 .. :try_end_10} :catch_0

    .line 753
    .line 754
    .line 755
    goto :goto_a

    .line 756
    :catch_c
    move-exception p1

    .line 757
    :try_start_11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object p1

    .line 761
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_11
    .catch Lorg/json/JSONException; {:try_start_11 .. :try_end_11} :catch_0

    .line 762
    .line 763
    .line 764
    goto :goto_a

    .line 765
    :goto_9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 766
    .line 767
    const-string v2, "JSON error: "

    .line 768
    .line 769
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 770
    .line 771
    .line 772
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    move-result-object p1

    .line 776
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 777
    .line 778
    .line 779
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object p1

    .line 783
    invoke-virtual {p2, v0, p1, v4}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 784
    .line 785
    .line 786
    :goto_a
    return-void

    .line 787
    :sswitch_data_0
    .sparse-switch
        -0x59804db0 -> :sswitch_e
        -0x3789da79 -> :sswitch_d
        -0x2dad73d5 -> :sswitch_c
        -0x2af4a94c -> :sswitch_b
        -0x2267c49c -> :sswitch_a
        -0x20b0f718 -> :sswitch_9
        -0xebc6f23 -> :sswitch_8
        -0xcd4cf9e -> :sswitch_7
        0xe6a45af -> :sswitch_6
        0x3436a200 -> :sswitch_5
        0x4341194a -> :sswitch_4
        0x52e10221 -> :sswitch_3
        0x5a408fa8 -> :sswitch_2
        0x63cbfa4a -> :sswitch_1
        0x7e576127 -> :sswitch_0
    .end sparse-switch

    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final p(Ll1/n;Lk1/k;)V
    .locals 6

    .line 1
    iget-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Le1/b;

    .line 4
    .line 5
    iget-object v1, v0, Le1/b;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LC/d;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    iget-object p1, p1, Ll1/n;->j:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x1

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, -0x1

    .line 27
    sparse-switch v1, :sswitch_data_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :sswitch_0
    const-string v1, "Scribe.isStylusHandwritingAvailable"

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v4, 0x2

    .line 41
    goto :goto_0

    .line 42
    :sswitch_1
    const-string v1, "Scribe.startStylusHandwriting"

    .line 43
    .line 44
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    move v4, v2

    .line 52
    goto :goto_0

    .line 53
    :sswitch_2
    const-string v1, "Scribe.isFeatureAvailable"

    .line 54
    .line 55
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    move v4, v3

    .line 63
    :goto_0
    const/16 p1, 0x22

    .line 64
    .line 65
    const-string v1, "error"

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    packed-switch v4, :pswitch_data_0

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2}, Lk1/k;->b()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    if-ge v2, p1, :cond_4

    .line 78
    .line 79
    const-string p1, "Requires API level 34 or higher."

    .line 80
    .line 81
    invoke-virtual {p2, v1, p1, v5}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_4
    :try_start_0
    iget-object p1, v0, Le1/b;->k:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p1, LC/d;

    .line 89
    .line 90
    iget-object p1, p1, LC/d;->k:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 93
    .line 94
    invoke-static {p1}, Lio/flutter/plugin/editing/h;->h(Landroid/view/inputmethod/InputMethodManager;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p2, p1}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catch_0
    move-exception p1

    .line 107
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p2, v1, p1, v5}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :pswitch_1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 116
    .line 117
    const/16 v2, 0x21

    .line 118
    .line 119
    if-ge p1, v2, :cond_5

    .line 120
    .line 121
    const-string p1, "Requires API level 33 or higher."

    .line 122
    .line 123
    invoke-virtual {p2, v1, p1, v5}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    :try_start_1
    iget-object p1, v0, Le1/b;->k:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p1, LC/d;

    .line 130
    .line 131
    iget-object v0, p1, LC/d;->k:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 134
    .line 135
    iget-object p1, p1, LC/d;->l:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast p1, Landroid/view/View;

    .line 138
    .line 139
    invoke-static {v0, p1}, La1/b;->n(Landroid/view/inputmethod/InputMethodManager;Landroid/view/View;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2, v5}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :catch_1
    move-exception p1

    .line 147
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p2, v1, p1, v5}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :pswitch_2
    :try_start_2
    iget-object v0, v0, Le1/b;->k:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v0, LC/d;

    .line 158
    .line 159
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 160
    .line 161
    if-lt v4, p1, :cond_6

    .line 162
    .line 163
    iget-object p1, v0, LC/d;->k:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 166
    .line 167
    invoke-static {p1}, Lio/flutter/plugin/editing/h;->h(Landroid/view/inputmethod/InputMethodManager;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_7

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    :cond_7
    move v2, v3

    .line 178
    :goto_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p2, p1}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 183
    .line 184
    .line 185
    goto :goto_2

    .line 186
    :catch_2
    move-exception p1

    .line 187
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {p2, v1, p1, v5}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :goto_2
    return-void

    .line 195
    :sswitch_data_0
    .sparse-switch
        -0x2a11fcff -> :sswitch_2
        0x68dc8e5d -> :sswitch_1
        0x7e58a2bc -> :sswitch_0
    .end sparse-switch

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final q(Ll1/n;Lk1/k;)V
    .locals 7

    .line 1
    iget-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Le1/b;

    .line 4
    .line 5
    iget-object v1, v0, Le1/b;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LH/p;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    iget-object v1, p1, Ll1/n;->j:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x2

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    const/4 v6, -0x1

    .line 28
    sparse-switch v2, :sswitch_data_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :sswitch_0
    const-string v2, "SensitiveContent.isSupported"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v6, v3

    .line 42
    goto :goto_0

    .line 43
    :sswitch_1
    const-string v2, "SensitiveContent.setContentSensitivity"

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    move v6, v5

    .line 53
    goto :goto_0

    .line 54
    :sswitch_2
    const-string v2, "SensitiveContent.getContentSensitivity"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    move v6, v4

    .line 64
    :goto_0
    const/4 v1, 0x0

    .line 65
    const-string v2, "error"

    .line 66
    .line 67
    packed-switch v6, :pswitch_data_0

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Lk1/k;->b()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :pswitch_0
    iget-object p1, v0, Le1/b;->k:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, LH/p;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 82
    .line 83
    const/16 v0, 0x23

    .line 84
    .line 85
    if-lt p1, v0, :cond_4

    .line 86
    .line 87
    move v4, v5

    .line 88
    :cond_4
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p2, p1}, Lk1/k;->d(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :pswitch_1
    iget-object p1, p1, Ll1/n;->k:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p1, Ljava/lang/Integer;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    :try_start_0
    iget-object v3, v0, Le1/b;->k:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v3, LH/p;

    .line 107
    .line 108
    invoke-static {v0, p1}, Le1/b;->c(Le1/b;I)I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    invoke-virtual {v3, p1}, LH/p;->j(I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :catch_0
    move-exception p1

    .line 117
    goto :goto_1

    .line 118
    :catch_1
    move-exception p1

    .line 119
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p2, v2, p1, v1}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :pswitch_2
    :try_start_1
    iget-object p1, v0, Le1/b;->k:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p1, LH/p;

    .line 130
    .line 131
    invoke-virtual {p1}, LH/p;->d()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_6

    .line 136
    .line 137
    if-eq p1, v5, :cond_5

    .line 138
    .line 139
    if-eq p1, v3, :cond_7

    .line 140
    .line 141
    const/4 v3, 0x3

    .line 142
    goto :goto_2

    .line 143
    :cond_5
    move v3, v5

    .line 144
    goto :goto_2

    .line 145
    :cond_6
    move v3, v4

    .line 146
    :cond_7
    :goto_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p2, p1}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_2

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :catch_2
    move-exception p1

    .line 155
    goto :goto_3

    .line 156
    :catch_3
    move-exception p1

    .line 157
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p2, v2, p1, v1}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    :goto_4
    return-void

    .line 165
    :sswitch_data_0
    .sparse-switch
        -0x7383582f -> :sswitch_2
        0x23a829dd -> :sswitch_1
        0x604c7e59 -> :sswitch_0
    .end sparse-switch

    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(J)I
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, v0

    .line 4
    .line 5
    if-gez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, -0x1

    .line 10
    return p1
.end method

.method public b(Ljava/lang/Object;LC/d;)V
    .locals 9

    .line 1
    iget-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LC/p;

    .line 4
    .line 5
    iget-object v1, v0, LC/p;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lio/flutter/view/c;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, v2}, LC/d;->J(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    check-cast p1, Ljava/util/HashMap;

    .line 17
    .line 18
    const-string v1, "type"

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    const-string v3, "data"

    .line 27
    .line 28
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    const/4 v5, 0x2

    .line 42
    const/4 v6, 0x1

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, -0x1

    .line 45
    sparse-switch v4, :sswitch_data_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :sswitch_0
    const-string v4, "longPress"

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v8, 0x4

    .line 59
    goto :goto_0

    .line 60
    :sswitch_1
    const-string v4, "focus"

    .line 61
    .line 62
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const/4 v8, 0x3

    .line 70
    goto :goto_0

    .line 71
    :sswitch_2
    const-string v4, "tap"

    .line 72
    .line 73
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move v8, v5

    .line 81
    goto :goto_0

    .line 82
    :sswitch_3
    const-string v4, "announce"

    .line 83
    .line 84
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-nez v1, :cond_4

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    move v8, v6

    .line 92
    goto :goto_0

    .line 93
    :sswitch_4
    const-string v4, "tooltip"

    .line 94
    .line 95
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-nez v1, :cond_5

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    move v8, v7

    .line 103
    :goto_0
    const-string v1, "message"

    .line 104
    .line 105
    const-string v4, "nodeId"

    .line 106
    .line 107
    packed-switch v8, :pswitch_data_0

    .line 108
    .line 109
    .line 110
    goto/16 :goto_1

    .line 111
    .line 112
    :pswitch_0
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Ljava/lang/Integer;

    .line 117
    .line 118
    if-eqz p1, :cond_8

    .line 119
    .line 120
    iget-object v0, v0, LC/p;->l:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Lio/flutter/view/c;

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, Lio/flutter/view/n;

    .line 131
    .line 132
    invoke-virtual {v0, p1, v5}, Lio/flutter/view/n;->h(II)V

    .line 133
    .line 134
    .line 135
    goto/16 :goto_1

    .line 136
    .line 137
    :pswitch_1
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    check-cast p1, Ljava/lang/Integer;

    .line 142
    .line 143
    if-eqz p1, :cond_8

    .line 144
    .line 145
    iget-object v0, v0, LC/p;->l:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, Lio/flutter/view/c;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Lio/flutter/view/n;

    .line 156
    .line 157
    const/16 v1, 0x8

    .line 158
    .line 159
    invoke-virtual {v0, p1, v1}, Lio/flutter/view/n;->h(II)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :pswitch_2
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    check-cast p1, Ljava/lang/Integer;

    .line 168
    .line 169
    if-eqz p1, :cond_8

    .line 170
    .line 171
    iget-object v0, v0, LC/p;->l:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v0, Lio/flutter/view/c;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v0, Lio/flutter/view/n;

    .line 182
    .line 183
    invoke-virtual {v0, p1, v6}, Lio/flutter/view/n;->h(II)V

    .line 184
    .line 185
    .line 186
    goto :goto_1

    .line 187
    :pswitch_3
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    check-cast p1, Ljava/lang/String;

    .line 192
    .line 193
    if-eqz p1, :cond_8

    .line 194
    .line 195
    iget-object v0, v0, LC/p;->l:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v0, Lio/flutter/view/c;

    .line 198
    .line 199
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 200
    .line 201
    const/16 v3, 0x24

    .line 202
    .line 203
    if-lt v1, v3, :cond_6

    .line 204
    .line 205
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    const-string v1, "AccessibilityBridge"

    .line 209
    .line 210
    const-string v3, "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)"

    .line 211
    .line 212
    invoke-static {v1, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    :cond_6
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v0, Lio/flutter/view/n;

    .line 218
    .line 219
    iget-object v0, v0, Lio/flutter/view/n;->a:Landroid/view/View;

    .line 220
    .line 221
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    goto :goto_1

    .line 225
    :pswitch_4
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    check-cast p1, Ljava/lang/String;

    .line 230
    .line 231
    if-eqz p1, :cond_8

    .line 232
    .line 233
    iget-object v0, v0, LC/p;->l:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v0, Lio/flutter/view/c;

    .line 236
    .line 237
    iget-object v0, v0, Lio/flutter/view/c;->a:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v0, Lio/flutter/view/n;

    .line 240
    .line 241
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 242
    .line 243
    const/16 v3, 0x1c

    .line 244
    .line 245
    if-lt v1, v3, :cond_7

    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_7
    const/16 v1, 0x20

    .line 249
    .line 250
    invoke-virtual {v0, v7, v1}, Lio/flutter/view/n;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-interface {v3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0, v1}, Lio/flutter/view/n;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 262
    .line 263
    .line 264
    :cond_8
    :goto_1
    invoke-virtual {p2, v2}, LC/d;->J(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    nop

    .line 269
    :sswitch_data_0
    .sparse-switch
        -0x43f42ffd -> :sswitch_4
        -0x26b86b97 -> :sswitch_3
        0x1bfa3 -> :sswitch_2
        0x5d154d8 -> :sswitch_1
        0x6ce9b27 -> :sswitch_0
    .end sparse-switch

    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d(I)J
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    invoke-static {p1}, Lr/k;->c(Z)V

    .line 7
    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    return-wide v0
.end method

.method public e(J)Ljava/util/List;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long p1, p1, v0

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Le1/b;->k:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Ljava/util/List;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 13
    .line 14
    return-object p1
.end method

.method public f()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public g(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ll1/n;

    .line 4
    .line 5
    iget-object v0, v0, Ll1/n;->j:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ln1/a;

    .line 8
    .line 9
    const/16 v1, 0x3e8

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Ll1/n;->l:La1/A;

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    new-instance v2, La1/A;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 22
    .line 23
    .line 24
    const/16 v3, 0x3f2

    .line 25
    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const-string v4, "alias"

    .line 31
    .line 32
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    const/16 v3, 0x3f5

    .line 36
    .line 37
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "allScroll"

    .line 42
    .line 43
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    const-string v4, "basic"

    .line 47
    .line 48
    invoke-virtual {v2, v4, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    const/16 v4, 0x3ee

    .line 52
    .line 53
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const-string v5, "cell"

    .line 58
    .line 59
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    const/16 v4, 0x3ea

    .line 63
    .line 64
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const-string v5, "click"

    .line 69
    .line 70
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    const/16 v4, 0x3e9

    .line 74
    .line 75
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const-string v5, "contextMenu"

    .line 80
    .line 81
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    const/16 v4, 0x3f3

    .line 85
    .line 86
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    const-string v5, "copy"

    .line 91
    .line 92
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    const/16 v4, 0x3f4

    .line 96
    .line 97
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    const-string v5, "forbidden"

    .line 102
    .line 103
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    const/16 v5, 0x3fc

    .line 107
    .line 108
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    const-string v6, "grab"

    .line 113
    .line 114
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    const/16 v5, 0x3fd

    .line 118
    .line 119
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    const-string v6, "grabbing"

    .line 124
    .line 125
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    const/16 v5, 0x3eb

    .line 129
    .line 130
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    const-string v6, "help"

    .line 135
    .line 136
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    const-string v5, "move"

    .line 140
    .line 141
    invoke-virtual {v2, v5, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    const/4 v3, 0x0

    .line 145
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    const-string v5, "none"

    .line 150
    .line 151
    invoke-virtual {v2, v5, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    const-string v3, "noDrop"

    .line 155
    .line 156
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    const/16 v3, 0x3ef

    .line 160
    .line 161
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    const-string v4, "precise"

    .line 166
    .line 167
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    const/16 v3, 0x3f0

    .line 171
    .line 172
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    const-string v4, "text"

    .line 177
    .line 178
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    const/16 v3, 0x3f6

    .line 182
    .line 183
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    const-string v4, "resizeColumn"

    .line 188
    .line 189
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    const/16 v4, 0x3f7

    .line 193
    .line 194
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    const-string v5, "resizeDown"

    .line 199
    .line 200
    invoke-virtual {v2, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    const/16 v5, 0x3f8

    .line 204
    .line 205
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    const-string v6, "resizeUpLeft"

    .line 210
    .line 211
    invoke-virtual {v2, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    const/16 v7, 0x3f9

    .line 215
    .line 216
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    const-string v8, "resizeDownRight"

    .line 221
    .line 222
    invoke-virtual {v2, v8, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    const-string v8, "resizeLeft"

    .line 226
    .line 227
    invoke-virtual {v2, v8, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    const-string v8, "resizeLeftRight"

    .line 231
    .line 232
    invoke-virtual {v2, v8, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    const-string v8, "resizeRight"

    .line 236
    .line 237
    invoke-virtual {v2, v8, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    const-string v3, "resizeRow"

    .line 241
    .line 242
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    const-string v3, "resizeUp"

    .line 246
    .line 247
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    const-string v3, "resizeUpDown"

    .line 251
    .line 252
    invoke-virtual {v2, v3, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2, v6, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    const-string v3, "resizeUpRight"

    .line 259
    .line 260
    invoke-virtual {v2, v3, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    const-string v3, "resizeUpLeftDownRight"

    .line 264
    .line 265
    invoke-virtual {v2, v3, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    const-string v3, "resizeUpRightDownLeft"

    .line 269
    .line 270
    invoke-virtual {v2, v3, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    const/16 v3, 0x3f1

    .line 274
    .line 275
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    const-string v4, "verticalText"

    .line 280
    .line 281
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    const/16 v3, 0x3ec

    .line 285
    .line 286
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    const-string v4, "wait"

    .line 291
    .line 292
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    const/16 v3, 0x3fa

    .line 296
    .line 297
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    const-string v4, "zoomIn"

    .line 302
    .line 303
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    const/16 v3, 0x3fb

    .line 307
    .line 308
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    const-string v4, "zoomOut"

    .line 313
    .line 314
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    sput-object v2, Ll1/n;->l:La1/A;

    .line 318
    .line 319
    :cond_0
    sget-object v2, Ll1/n;->l:La1/A;

    .line 320
    .line 321
    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    check-cast p1, Ljava/lang/Integer;

    .line 326
    .line 327
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 328
    .line 329
    .line 330
    move-result p1

    .line 331
    move-object v1, v0

    .line 332
    check-cast v1, La1/r;

    .line 333
    .line 334
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-static {v1, p1}, Landroid/view/PointerIcon;->getSystemIcon(Landroid/content/Context;I)Landroid/view/PointerIcon;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    invoke-interface {v0, p1}, Ln1/a;->setPointerIcon(Landroid/view/PointerIcon;)V

    .line 343
    .line 344
    .line 345
    return-void
.end method

.method public h(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM/d;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LM/d;->a(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public i(IILT/p;)V
    .locals 23

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p0

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v2, Le1/b;->k:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v5, v4

    .line 12
    check-cast v5, Ll0/d;

    .line 13
    .line 14
    iget-object v4, v5, Ll0/d;->b:Ll0/e;

    .line 15
    .line 16
    iget-object v6, v5, Ll0/d;->c:Landroid/util/SparseArray;

    .line 17
    .line 18
    iget-object v7, v5, Ll0/d;->k:Lr/o;

    .line 19
    .line 20
    iget-object v8, v5, Ll0/d;->i:Lr/o;

    .line 21
    .line 22
    const/16 v9, 0xa1

    .line 23
    .line 24
    const/16 v10, 0xa3

    .line 25
    .line 26
    const/4 v11, 0x0

    .line 27
    const/4 v12, 0x2

    .line 28
    const/4 v13, 0x4

    .line 29
    const/4 v14, 0x1

    .line 30
    const/4 v15, 0x0

    .line 31
    if-eq v0, v9, :cond_b

    .line 32
    .line 33
    if-eq v0, v10, :cond_b

    .line 34
    .line 35
    const/16 v4, 0xa5

    .line 36
    .line 37
    if-eq v0, v4, :cond_8

    .line 38
    .line 39
    const/16 v4, 0x41ed

    .line 40
    .line 41
    if-eq v0, v4, :cond_5

    .line 42
    .line 43
    const/16 v4, 0x4255

    .line 44
    .line 45
    if-eq v0, v4, :cond_4

    .line 46
    .line 47
    const/16 v4, 0x47e2

    .line 48
    .line 49
    if-eq v0, v4, :cond_3

    .line 50
    .line 51
    const/16 v4, 0x53ab

    .line 52
    .line 53
    if-eq v0, v4, :cond_2

    .line 54
    .line 55
    const/16 v4, 0x63a2

    .line 56
    .line 57
    if-eq v0, v4, :cond_1

    .line 58
    .line 59
    const/16 v4, 0x7672

    .line 60
    .line 61
    if-ne v0, v4, :cond_0

    .line 62
    .line 63
    invoke-virtual {v5, v0}, Ll0/d;->d(I)V

    .line 64
    .line 65
    .line 66
    iget-object v0, v5, Ll0/d;->w:Ll0/c;

    .line 67
    .line 68
    new-array v4, v1, [B

    .line 69
    .line 70
    iput-object v4, v0, Ll0/c;->w:[B

    .line 71
    .line 72
    invoke-interface {v3, v4, v15, v1}, LT/p;->readFully([BII)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v3, "Unexpected id: "

    .line 79
    .line 80
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v11, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    throw v0

    .line 95
    :cond_1
    invoke-virtual {v5, v0}, Ll0/d;->d(I)V

    .line 96
    .line 97
    .line 98
    iget-object v0, v5, Ll0/d;->w:Ll0/c;

    .line 99
    .line 100
    new-array v4, v1, [B

    .line 101
    .line 102
    iput-object v4, v0, Ll0/c;->k:[B

    .line 103
    .line 104
    invoke-interface {v3, v4, v15, v1}, LT/p;->readFully([BII)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_2
    iget-object v0, v7, Lr/o;->a:[B

    .line 109
    .line 110
    invoke-static {v0, v15}, Ljava/util/Arrays;->fill([BB)V

    .line 111
    .line 112
    .line 113
    iget-object v0, v7, Lr/o;->a:[B

    .line 114
    .line 115
    rsub-int/lit8 v4, v1, 0x4

    .line 116
    .line 117
    invoke-interface {v3, v0, v4, v1}, LT/p;->readFully([BII)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v7, v15}, Lr/o;->G(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v7}, Lr/o;->w()J

    .line 124
    .line 125
    .line 126
    move-result-wide v0

    .line 127
    long-to-int v0, v0

    .line 128
    iput v0, v5, Ll0/d;->y:I

    .line 129
    .line 130
    return-void

    .line 131
    :cond_3
    new-array v4, v1, [B

    .line 132
    .line 133
    invoke-interface {v3, v4, v15, v1}, LT/p;->readFully([BII)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v5, v0}, Ll0/d;->d(I)V

    .line 137
    .line 138
    .line 139
    iget-object v0, v5, Ll0/d;->w:Ll0/c;

    .line 140
    .line 141
    new-instance v1, LT/H;

    .line 142
    .line 143
    invoke-direct {v1, v14, v15, v15, v4}, LT/H;-><init>(III[B)V

    .line 144
    .line 145
    .line 146
    iput-object v1, v0, Ll0/c;->j:LT/H;

    .line 147
    .line 148
    return-void

    .line 149
    :cond_4
    invoke-virtual {v5, v0}, Ll0/d;->d(I)V

    .line 150
    .line 151
    .line 152
    iget-object v0, v5, Ll0/d;->w:Ll0/c;

    .line 153
    .line 154
    new-array v4, v1, [B

    .line 155
    .line 156
    iput-object v4, v0, Ll0/c;->i:[B

    .line 157
    .line 158
    invoke-interface {v3, v4, v15, v1}, LT/p;->readFully([BII)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_5
    invoke-virtual {v5, v0}, Ll0/d;->d(I)V

    .line 163
    .line 164
    .line 165
    iget-object v0, v5, Ll0/d;->w:Ll0/c;

    .line 166
    .line 167
    iget v4, v0, Ll0/c;->g:I

    .line 168
    .line 169
    const v5, 0x64767643

    .line 170
    .line 171
    .line 172
    if-eq v4, v5, :cond_7

    .line 173
    .line 174
    const v5, 0x64766343

    .line 175
    .line 176
    .line 177
    if-ne v4, v5, :cond_6

    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_6
    invoke-interface {v3, v1}, LT/p;->q(I)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_7
    :goto_0
    new-array v4, v1, [B

    .line 185
    .line 186
    iput-object v4, v0, Ll0/c;->O:[B

    .line 187
    .line 188
    invoke-interface {v3, v4, v15, v1}, LT/p;->readFully([BII)V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :cond_8
    iget v0, v5, Ll0/d;->I:I

    .line 193
    .line 194
    if-eq v0, v12, :cond_9

    .line 195
    .line 196
    goto/16 :goto_12

    .line 197
    .line 198
    :cond_9
    iget v0, v5, Ll0/d;->O:I

    .line 199
    .line 200
    invoke-virtual {v6, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    check-cast v0, Ll0/c;

    .line 205
    .line 206
    iget v4, v5, Ll0/d;->R:I

    .line 207
    .line 208
    iget-object v5, v5, Ll0/d;->p:Lr/o;

    .line 209
    .line 210
    if-ne v4, v13, :cond_a

    .line 211
    .line 212
    const-string v4, "V_VP9"

    .line 213
    .line 214
    iget-object v0, v0, Ll0/c;->b:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_a

    .line 221
    .line 222
    invoke-virtual {v5, v1}, Lr/o;->D(I)V

    .line 223
    .line 224
    .line 225
    iget-object v0, v5, Lr/o;->a:[B

    .line 226
    .line 227
    invoke-interface {v3, v0, v15, v1}, LT/p;->readFully([BII)V

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :cond_a
    invoke-interface {v3, v1}, LT/p;->q(I)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_b
    iget v7, v5, Ll0/d;->I:I

    .line 236
    .line 237
    const/16 v9, 0x8

    .line 238
    .line 239
    if-nez v7, :cond_c

    .line 240
    .line 241
    invoke-virtual {v4, v3, v15, v14, v9}, Ll0/e;->b(LT/p;ZZI)J

    .line 242
    .line 243
    .line 244
    move-result-wide v10

    .line 245
    long-to-int v10, v10

    .line 246
    iput v10, v5, Ll0/d;->O:I

    .line 247
    .line 248
    iget v4, v4, Ll0/e;->c:I

    .line 249
    .line 250
    iput v4, v5, Ll0/d;->P:I

    .line 251
    .line 252
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    iput-wide v10, v5, Ll0/d;->K:J

    .line 258
    .line 259
    iput v14, v5, Ll0/d;->I:I

    .line 260
    .line 261
    invoke-virtual {v8, v15}, Lr/o;->D(I)V

    .line 262
    .line 263
    .line 264
    :cond_c
    iget v4, v5, Ll0/d;->O:I

    .line 265
    .line 266
    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    move-object v6, v4

    .line 271
    check-cast v6, Ll0/c;

    .line 272
    .line 273
    if-nez v6, :cond_d

    .line 274
    .line 275
    iget v0, v5, Ll0/d;->P:I

    .line 276
    .line 277
    sub-int v0, v1, v0

    .line 278
    .line 279
    invoke-interface {v3, v0}, LT/p;->q(I)V

    .line 280
    .line 281
    .line 282
    iput v15, v5, Ll0/d;->I:I

    .line 283
    .line 284
    return-void

    .line 285
    :cond_d
    iget-object v4, v6, Ll0/c;->Y:LT/I;

    .line 286
    .line 287
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    iget v4, v5, Ll0/d;->I:I

    .line 291
    .line 292
    if-ne v4, v14, :cond_22

    .line 293
    .line 294
    const/4 v4, 0x3

    .line 295
    invoke-virtual {v5, v3, v4}, Ll0/d;->j(LT/p;I)V

    .line 296
    .line 297
    .line 298
    iget-object v10, v8, Lr/o;->a:[B

    .line 299
    .line 300
    aget-byte v10, v10, v12

    .line 301
    .line 302
    and-int/lit8 v10, v10, 0x6

    .line 303
    .line 304
    shr-int/2addr v10, v14

    .line 305
    const/16 v11, 0xff

    .line 306
    .line 307
    if-nez v10, :cond_10

    .line 308
    .line 309
    iput v14, v5, Ll0/d;->M:I

    .line 310
    .line 311
    iget-object v10, v5, Ll0/d;->N:[I

    .line 312
    .line 313
    if-nez v10, :cond_e

    .line 314
    .line 315
    new-array v10, v14, [I

    .line 316
    .line 317
    goto :goto_1

    .line 318
    :cond_e
    array-length v13, v10

    .line 319
    if-lt v13, v14, :cond_f

    .line 320
    .line 321
    goto :goto_1

    .line 322
    :cond_f
    array-length v10, v10

    .line 323
    mul-int/2addr v10, v12

    .line 324
    invoke-static {v10, v14}, Ljava/lang/Math;->max(II)I

    .line 325
    .line 326
    .line 327
    move-result v10

    .line 328
    new-array v10, v10, [I

    .line 329
    .line 330
    :goto_1
    iput-object v10, v5, Ll0/d;->N:[I

    .line 331
    .line 332
    iget v13, v5, Ll0/d;->P:I

    .line 333
    .line 334
    sub-int/2addr v1, v13

    .line 335
    sub-int/2addr v1, v4

    .line 336
    aput v1, v10, v15

    .line 337
    .line 338
    :goto_2
    move/from16 v17, v14

    .line 339
    .line 340
    move/from16 v19, v15

    .line 341
    .line 342
    goto/16 :goto_b

    .line 343
    .line 344
    :cond_10
    invoke-virtual {v5, v3, v13}, Ll0/d;->j(LT/p;I)V

    .line 345
    .line 346
    .line 347
    iget-object v7, v8, Lr/o;->a:[B

    .line 348
    .line 349
    aget-byte v7, v7, v4

    .line 350
    .line 351
    and-int/2addr v7, v11

    .line 352
    add-int/2addr v7, v14

    .line 353
    iput v7, v5, Ll0/d;->M:I

    .line 354
    .line 355
    move/from16 v17, v13

    .line 356
    .line 357
    iget-object v13, v5, Ll0/d;->N:[I

    .line 358
    .line 359
    if-nez v13, :cond_11

    .line 360
    .line 361
    new-array v13, v7, [I

    .line 362
    .line 363
    goto :goto_3

    .line 364
    :cond_11
    array-length v9, v13

    .line 365
    if-lt v9, v7, :cond_12

    .line 366
    .line 367
    goto :goto_3

    .line 368
    :cond_12
    array-length v9, v13

    .line 369
    mul-int/2addr v9, v12

    .line 370
    invoke-static {v9, v7}, Ljava/lang/Math;->max(II)I

    .line 371
    .line 372
    .line 373
    move-result v7

    .line 374
    new-array v13, v7, [I

    .line 375
    .line 376
    :goto_3
    iput-object v13, v5, Ll0/d;->N:[I

    .line 377
    .line 378
    if-ne v10, v12, :cond_13

    .line 379
    .line 380
    iget v4, v5, Ll0/d;->P:I

    .line 381
    .line 382
    sub-int/2addr v1, v4

    .line 383
    add-int/lit8 v1, v1, -0x4

    .line 384
    .line 385
    iget v4, v5, Ll0/d;->M:I

    .line 386
    .line 387
    div-int/2addr v1, v4

    .line 388
    invoke-static {v13, v15, v4, v1}, Ljava/util/Arrays;->fill([IIII)V

    .line 389
    .line 390
    .line 391
    goto :goto_2

    .line 392
    :cond_13
    if-ne v10, v14, :cond_16

    .line 393
    .line 394
    move v4, v15

    .line 395
    move v7, v4

    .line 396
    move/from16 v13, v17

    .line 397
    .line 398
    :goto_4
    iget v9, v5, Ll0/d;->M:I

    .line 399
    .line 400
    sub-int/2addr v9, v14

    .line 401
    if-ge v4, v9, :cond_15

    .line 402
    .line 403
    iget-object v9, v5, Ll0/d;->N:[I

    .line 404
    .line 405
    aput v15, v9, v4

    .line 406
    .line 407
    :goto_5
    add-int/lit8 v9, v13, 0x1

    .line 408
    .line 409
    invoke-virtual {v5, v3, v9}, Ll0/d;->j(LT/p;I)V

    .line 410
    .line 411
    .line 412
    iget-object v10, v8, Lr/o;->a:[B

    .line 413
    .line 414
    aget-byte v10, v10, v13

    .line 415
    .line 416
    and-int/2addr v10, v11

    .line 417
    iget-object v13, v5, Ll0/d;->N:[I

    .line 418
    .line 419
    aget v16, v13, v4

    .line 420
    .line 421
    add-int v16, v16, v10

    .line 422
    .line 423
    aput v16, v13, v4

    .line 424
    .line 425
    if-eq v10, v11, :cond_14

    .line 426
    .line 427
    add-int v7, v7, v16

    .line 428
    .line 429
    add-int/lit8 v4, v4, 0x1

    .line 430
    .line 431
    move v13, v9

    .line 432
    goto :goto_4

    .line 433
    :cond_14
    move v13, v9

    .line 434
    goto :goto_5

    .line 435
    :cond_15
    iget-object v4, v5, Ll0/d;->N:[I

    .line 436
    .line 437
    iget v10, v5, Ll0/d;->P:I

    .line 438
    .line 439
    sub-int/2addr v1, v10

    .line 440
    sub-int/2addr v1, v13

    .line 441
    sub-int/2addr v1, v7

    .line 442
    aput v1, v4, v9

    .line 443
    .line 444
    goto :goto_2

    .line 445
    :cond_16
    if-ne v10, v4, :cond_21

    .line 446
    .line 447
    move v4, v15

    .line 448
    move v7, v4

    .line 449
    move/from16 v13, v17

    .line 450
    .line 451
    :goto_6
    iget v9, v5, Ll0/d;->M:I

    .line 452
    .line 453
    sub-int/2addr v9, v14

    .line 454
    if-ge v4, v9, :cond_1e

    .line 455
    .line 456
    iget-object v9, v5, Ll0/d;->N:[I

    .line 457
    .line 458
    aput v15, v9, v4

    .line 459
    .line 460
    add-int/lit8 v9, v13, 0x1

    .line 461
    .line 462
    invoke-virtual {v5, v3, v9}, Ll0/d;->j(LT/p;I)V

    .line 463
    .line 464
    .line 465
    iget-object v10, v8, Lr/o;->a:[B

    .line 466
    .line 467
    aget-byte v10, v10, v13

    .line 468
    .line 469
    if-eqz v10, :cond_1d

    .line 470
    .line 471
    move/from16 v17, v14

    .line 472
    .line 473
    move v10, v15

    .line 474
    :goto_7
    const/16 v14, 0x8

    .line 475
    .line 476
    if-ge v10, v14, :cond_19

    .line 477
    .line 478
    rsub-int/lit8 v14, v10, 0x7

    .line 479
    .line 480
    shl-int v14, v17, v14

    .line 481
    .line 482
    move/from16 v19, v15

    .line 483
    .line 484
    iget-object v15, v8, Lr/o;->a:[B

    .line 485
    .line 486
    aget-byte v15, v15, v13

    .line 487
    .line 488
    and-int/2addr v15, v14

    .line 489
    if-eqz v15, :cond_18

    .line 490
    .line 491
    add-int v15, v9, v10

    .line 492
    .line 493
    invoke-virtual {v5, v3, v15}, Ll0/d;->j(LT/p;I)V

    .line 494
    .line 495
    .line 496
    iget-object v12, v8, Lr/o;->a:[B

    .line 497
    .line 498
    aget-byte v12, v12, v13

    .line 499
    .line 500
    and-int/2addr v12, v11

    .line 501
    not-int v13, v14

    .line 502
    and-int/2addr v12, v13

    .line 503
    int-to-long v12, v12

    .line 504
    :goto_8
    if-ge v9, v15, :cond_17

    .line 505
    .line 506
    const/16 v18, 0x8

    .line 507
    .line 508
    shl-long v12, v12, v18

    .line 509
    .line 510
    iget-object v14, v8, Lr/o;->a:[B

    .line 511
    .line 512
    add-int/lit8 v20, v9, 0x1

    .line 513
    .line 514
    aget-byte v9, v14, v9

    .line 515
    .line 516
    and-int/2addr v9, v11

    .line 517
    move-wide/from16 v21, v12

    .line 518
    .line 519
    int-to-long v11, v9

    .line 520
    or-long v12, v21, v11

    .line 521
    .line 522
    move/from16 v9, v20

    .line 523
    .line 524
    const/16 v11, 0xff

    .line 525
    .line 526
    goto :goto_8

    .line 527
    :cond_17
    if-lez v4, :cond_1a

    .line 528
    .line 529
    mul-int/lit8 v10, v10, 0x7

    .line 530
    .line 531
    add-int/lit8 v10, v10, 0x6

    .line 532
    .line 533
    const-wide/16 v20, 0x1

    .line 534
    .line 535
    shl-long v9, v20, v10

    .line 536
    .line 537
    sub-long v9, v9, v20

    .line 538
    .line 539
    sub-long/2addr v12, v9

    .line 540
    goto :goto_9

    .line 541
    :cond_18
    add-int/lit8 v10, v10, 0x1

    .line 542
    .line 543
    move/from16 v15, v19

    .line 544
    .line 545
    const/16 v11, 0xff

    .line 546
    .line 547
    const/4 v12, 0x2

    .line 548
    goto :goto_7

    .line 549
    :cond_19
    move/from16 v19, v15

    .line 550
    .line 551
    const-wide/16 v12, 0x0

    .line 552
    .line 553
    move v15, v9

    .line 554
    :cond_1a
    :goto_9
    const-wide/32 v9, -0x80000000

    .line 555
    .line 556
    .line 557
    cmp-long v9, v12, v9

    .line 558
    .line 559
    if-ltz v9, :cond_1c

    .line 560
    .line 561
    const-wide/32 v9, 0x7fffffff

    .line 562
    .line 563
    .line 564
    cmp-long v9, v12, v9

    .line 565
    .line 566
    if-gtz v9, :cond_1c

    .line 567
    .line 568
    long-to-int v9, v12

    .line 569
    iget-object v10, v5, Ll0/d;->N:[I

    .line 570
    .line 571
    if-nez v4, :cond_1b

    .line 572
    .line 573
    goto :goto_a

    .line 574
    :cond_1b
    add-int/lit8 v11, v4, -0x1

    .line 575
    .line 576
    aget v11, v10, v11

    .line 577
    .line 578
    add-int/2addr v9, v11

    .line 579
    :goto_a
    aput v9, v10, v4

    .line 580
    .line 581
    add-int/2addr v7, v9

    .line 582
    add-int/lit8 v4, v4, 0x1

    .line 583
    .line 584
    move v13, v15

    .line 585
    move/from16 v14, v17

    .line 586
    .line 587
    move/from16 v15, v19

    .line 588
    .line 589
    const/16 v11, 0xff

    .line 590
    .line 591
    const/4 v12, 0x2

    .line 592
    goto/16 :goto_6

    .line 593
    .line 594
    :cond_1c
    const-string v0, "EBML lacing sample size out of range."

    .line 595
    .line 596
    const/4 v1, 0x0

    .line 597
    invoke-static {v1, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    throw v0

    .line 602
    :cond_1d
    const/4 v1, 0x0

    .line 603
    const-string v0, "No valid varint length mask found"

    .line 604
    .line 605
    invoke-static {v1, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    throw v0

    .line 610
    :cond_1e
    move/from16 v17, v14

    .line 611
    .line 612
    move/from16 v19, v15

    .line 613
    .line 614
    iget-object v4, v5, Ll0/d;->N:[I

    .line 615
    .line 616
    iget v10, v5, Ll0/d;->P:I

    .line 617
    .line 618
    sub-int/2addr v1, v10

    .line 619
    sub-int/2addr v1, v13

    .line 620
    sub-int/2addr v1, v7

    .line 621
    aput v1, v4, v9

    .line 622
    .line 623
    :goto_b
    iget-object v1, v8, Lr/o;->a:[B

    .line 624
    .line 625
    aget-byte v4, v1, v19

    .line 626
    .line 627
    const/16 v18, 0x8

    .line 628
    .line 629
    shl-int/lit8 v4, v4, 0x8

    .line 630
    .line 631
    aget-byte v1, v1, v17

    .line 632
    .line 633
    const/16 v14, 0xff

    .line 634
    .line 635
    and-int/2addr v1, v14

    .line 636
    or-int/2addr v1, v4

    .line 637
    iget-wide v9, v5, Ll0/d;->D:J

    .line 638
    .line 639
    int-to-long v11, v1

    .line 640
    invoke-virtual {v5, v11, v12}, Ll0/d;->l(J)J

    .line 641
    .line 642
    .line 643
    move-result-wide v11

    .line 644
    add-long/2addr v11, v9

    .line 645
    iput-wide v11, v5, Ll0/d;->J:J

    .line 646
    .line 647
    iget v1, v6, Ll0/c;->d:I

    .line 648
    .line 649
    const/4 v4, 0x2

    .line 650
    if-eq v1, v4, :cond_20

    .line 651
    .line 652
    const/16 v7, 0xa3

    .line 653
    .line 654
    if-ne v0, v7, :cond_1f

    .line 655
    .line 656
    iget-object v1, v8, Lr/o;->a:[B

    .line 657
    .line 658
    aget-byte v1, v1, v4

    .line 659
    .line 660
    const/16 v8, 0x80

    .line 661
    .line 662
    and-int/2addr v1, v8

    .line 663
    if-ne v1, v8, :cond_1f

    .line 664
    .line 665
    goto :goto_c

    .line 666
    :cond_1f
    move/from16 v1, v19

    .line 667
    .line 668
    goto :goto_d

    .line 669
    :cond_20
    :goto_c
    move/from16 v1, v17

    .line 670
    .line 671
    :goto_d
    iput v1, v5, Ll0/d;->Q:I

    .line 672
    .line 673
    iput v4, v5, Ll0/d;->I:I

    .line 674
    .line 675
    move/from16 v1, v19

    .line 676
    .line 677
    iput v1, v5, Ll0/d;->L:I

    .line 678
    .line 679
    :goto_e
    const/16 v7, 0xa3

    .line 680
    .line 681
    goto :goto_f

    .line 682
    :cond_21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 683
    .line 684
    const-string v1, "Unexpected lacing value: "

    .line 685
    .line 686
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 690
    .line 691
    .line 692
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    const/4 v1, 0x0

    .line 697
    invoke-static {v1, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    throw v0

    .line 702
    :cond_22
    move/from16 v17, v14

    .line 703
    .line 704
    goto :goto_e

    .line 705
    :goto_f
    if-ne v0, v7, :cond_24

    .line 706
    .line 707
    :goto_10
    iget v0, v5, Ll0/d;->L:I

    .line 708
    .line 709
    iget v1, v5, Ll0/d;->M:I

    .line 710
    .line 711
    if-ge v0, v1, :cond_23

    .line 712
    .line 713
    iget-object v1, v5, Ll0/d;->N:[I

    .line 714
    .line 715
    aget v0, v1, v0

    .line 716
    .line 717
    const/4 v1, 0x0

    .line 718
    invoke-virtual {v5, v3, v6, v0, v1}, Ll0/d;->m(LT/p;Ll0/c;IZ)I

    .line 719
    .line 720
    .line 721
    move-result v10

    .line 722
    iget-wide v0, v5, Ll0/d;->J:J

    .line 723
    .line 724
    iget v4, v5, Ll0/d;->L:I

    .line 725
    .line 726
    iget v7, v6, Ll0/c;->e:I

    .line 727
    .line 728
    mul-int/2addr v4, v7

    .line 729
    div-int/lit16 v4, v4, 0x3e8

    .line 730
    .line 731
    int-to-long v7, v4

    .line 732
    add-long/2addr v7, v0

    .line 733
    iget v9, v5, Ll0/d;->Q:I

    .line 734
    .line 735
    const/4 v11, 0x0

    .line 736
    invoke-virtual/range {v5 .. v11}, Ll0/d;->f(Ll0/c;JIII)V

    .line 737
    .line 738
    .line 739
    iget v0, v5, Ll0/d;->L:I

    .line 740
    .line 741
    add-int/lit8 v0, v0, 0x1

    .line 742
    .line 743
    iput v0, v5, Ll0/d;->L:I

    .line 744
    .line 745
    goto :goto_10

    .line 746
    :cond_23
    const/4 v1, 0x0

    .line 747
    iput v1, v5, Ll0/d;->I:I

    .line 748
    .line 749
    return-void

    .line 750
    :cond_24
    :goto_11
    iget v0, v5, Ll0/d;->L:I

    .line 751
    .line 752
    iget v1, v5, Ll0/d;->M:I

    .line 753
    .line 754
    if-ge v0, v1, :cond_25

    .line 755
    .line 756
    iget-object v1, v5, Ll0/d;->N:[I

    .line 757
    .line 758
    aget v4, v1, v0

    .line 759
    .line 760
    move/from16 v7, v17

    .line 761
    .line 762
    invoke-virtual {v5, v3, v6, v4, v7}, Ll0/d;->m(LT/p;Ll0/c;IZ)I

    .line 763
    .line 764
    .line 765
    move-result v4

    .line 766
    aput v4, v1, v0

    .line 767
    .line 768
    iget v0, v5, Ll0/d;->L:I

    .line 769
    .line 770
    add-int/2addr v0, v7

    .line 771
    iput v0, v5, Ll0/d;->L:I

    .line 772
    .line 773
    goto :goto_11

    .line 774
    :cond_25
    :goto_12
    return-void
.end method

.method public j(Ll1/n;Lk1/k;)V
    .locals 45

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    iget v3, v1, Le1/b;->j:I

    const-string v4, "setDirection"

    const-string v5, "touch"

    const-string v6, "clearFocus"

    const-string v7, "create"

    const-string v8, "id"

    const-string v9, "direction"

    const-string v10, "height"

    const-string v11, "width"

    const/4 v13, 0x2

    const-string v12, "error"

    const/4 v15, 0x0

    const/16 v25, 0x0

    const/4 v14, 0x1

    packed-switch v3, :pswitch_data_0

    .line 1
    :pswitch_0
    const-string v3, "data"

    iget-object v4, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v4, LC/d;

    .line 2
    iget-object v5, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v5, Lio/flutter/plugin/editing/k;

    if-nez v5, :cond_0

    goto/16 :goto_d

    .line 3
    :cond_0
    iget-object v5, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    .line 4
    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 5
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    sparse-switch v6, :sswitch_data_0

    :goto_0
    const/16 v16, -0x1

    goto/16 :goto_1

    :sswitch_0
    const-string v6, "TextInput.requestAutofill"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    const/16 v16, 0x9

    goto/16 :goto_1

    :sswitch_1
    const-string v6, "TextInput.clearClient"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    const/16 v16, 0x8

    goto/16 :goto_1

    :sswitch_2
    const-string v6, "TextInput.finishAutofillContext"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    goto :goto_0

    :cond_3
    const/16 v16, 0x7

    goto :goto_1

    :sswitch_3
    const-string v6, "TextInput.setEditableSizeAndTransform"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    goto :goto_0

    :cond_4
    const/16 v16, 0x6

    goto :goto_1

    :sswitch_4
    const-string v6, "TextInput.sendAppPrivateCommand"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_0

    :cond_5
    const/16 v16, 0x5

    goto :goto_1

    :sswitch_5
    const-string v6, "TextInput.show"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_0

    :cond_6
    const/16 v16, 0x4

    goto :goto_1

    :sswitch_6
    const-string v6, "TextInput.hide"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    goto :goto_0

    :cond_7
    const/16 v16, 0x3

    goto :goto_1

    :sswitch_7
    const-string v6, "TextInput.setClient"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_0

    :cond_8
    move/from16 v16, v13

    goto :goto_1

    :sswitch_8
    const-string v6, "TextInput.setEditingState"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_0

    :cond_9
    move/from16 v16, v14

    goto :goto_1

    :sswitch_9
    const-string v6, "TextInput.setPlatformViewClient"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    goto :goto_0

    :cond_a
    move/from16 v16, v25

    :goto_1
    const/16 v5, 0x1a

    packed-switch v16, :pswitch_data_1

    .line 6
    invoke-virtual {v2}, Lk1/k;->b()V

    goto/16 :goto_d

    .line 7
    :pswitch_1
    iget-object v0, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v0, Lio/flutter/plugin/editing/k;

    .line 8
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->a:Lio/flutter/plugin/editing/m;

    .line 9
    iget-object v3, v0, Lio/flutter/plugin/editing/m;->a:Landroid/view/View;

    .line 10
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v4, v5, :cond_b

    iget-object v4, v0, Lio/flutter/plugin/editing/m;->c:Landroid/view/autofill/AutofillManager;

    if-eqz v4, :cond_b

    .line 11
    iget-object v4, v0, Lio/flutter/plugin/editing/m;->g:Landroid/util/SparseArray;

    if-eqz v4, :cond_b

    .line 12
    iget-object v4, v0, Lio/flutter/plugin/editing/m;->f:Lk1/o;

    iget-object v4, v4, Lk1/o;->j:LL/T;

    iget-object v4, v4, LL/T;->j:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    .line 13
    new-array v5, v13, [I

    .line 14
    invoke-virtual {v3, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 15
    new-instance v6, Landroid/graphics/Rect;

    iget-object v7, v0, Lio/flutter/plugin/editing/m;->m:Landroid/graphics/Rect;

    invoke-direct {v6, v7}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 16
    aget v7, v5, v25

    aget v5, v5, v14

    invoke-virtual {v6, v7, v5}, Landroid/graphics/Rect;->offset(II)V

    .line 17
    iget-object v0, v0, Lio/flutter/plugin/editing/m;->c:Landroid/view/autofill/AutofillManager;

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v4

    invoke-static {v0, v3, v4, v6}, LR/d;->x(Landroid/view/autofill/AutofillManager;Landroid/view/View;ILandroid/graphics/Rect;)V

    .line 18
    :cond_b
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_d

    .line 19
    :pswitch_2
    iget-object v0, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v0, Lio/flutter/plugin/editing/k;

    .line 20
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->a:Lio/flutter/plugin/editing/m;

    .line 21
    iget-object v3, v0, Lio/flutter/plugin/editing/m;->a:Landroid/view/View;

    .line 22
    iget-object v4, v0, Lio/flutter/plugin/editing/m;->e:Lio/flutter/plugin/editing/l;

    iget v4, v4, Lio/flutter/plugin/editing/l;->a:I

    const/4 v5, 0x3

    if-ne v4, v5, :cond_c

    goto :goto_2

    .line 23
    :cond_c
    iget-object v4, v0, Lio/flutter/plugin/editing/m;->h:Lio/flutter/plugin/editing/g;

    invoke-virtual {v4, v0}, Lio/flutter/plugin/editing/g;->e(Lio/flutter/plugin/editing/f;)V

    .line 24
    invoke-virtual {v0}, Lio/flutter/plugin/editing/m;->d()V

    .line 25
    iput-object v15, v0, Lio/flutter/plugin/editing/m;->f:Lk1/o;

    .line 26
    invoke-virtual {v0, v15}, Lio/flutter/plugin/editing/m;->e(Lk1/o;)V

    .line 27
    new-instance v4, Lio/flutter/plugin/editing/l;

    move/from16 v5, v25

    invoke-direct {v4, v14, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    iput-object v4, v0, Lio/flutter/plugin/editing/m;->e:Lio/flutter/plugin/editing/l;

    .line 28
    iput-object v15, v0, Lio/flutter/plugin/editing/m;->m:Landroid/graphics/Rect;

    .line 29
    sget v4, Ll/d;->a:I

    .line 30
    invoke-static {v3}, Ll/c;->a(Landroid/view/View;)Ll/q;

    move-result-object v4

    if-eqz v4, :cond_d

    .line 31
    iget-object v4, v4, Ll/q;->a:Ll/o;

    const/16 v5, 0x8

    invoke-virtual {v4, v5}, Ll/o;->m(I)Z

    move-result v4

    if-nez v4, :cond_d

    .line 32
    iget-object v0, v0, Lio/flutter/plugin/editing/m;->b:Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v0, v3}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 33
    :cond_d
    :goto_2
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_d

    .line 34
    :pswitch_3
    iget-object v3, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/editing/k;

    .line 35
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 36
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v4, v5, :cond_10

    .line 37
    iget-object v3, v3, Lio/flutter/plugin/editing/k;->a:Lio/flutter/plugin/editing/m;

    .line 38
    iget-object v3, v3, Lio/flutter/plugin/editing/m;->c:Landroid/view/autofill/AutofillManager;

    if-nez v3, :cond_e

    goto :goto_3

    :cond_e
    if-eqz v0, :cond_f

    .line 39
    invoke-static {v3}, LR/d;->v(Landroid/view/autofill/AutofillManager;)V

    goto :goto_3

    .line 40
    :cond_f
    invoke-static {v3}, LR/d;->D(Landroid/view/autofill/AutofillManager;)V

    goto :goto_3

    .line 41
    :cond_10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    :goto_3
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_d

    .line 43
    :pswitch_4
    :try_start_0
    check-cast v0, Lorg/json/JSONObject;

    .line 44
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    move-result-wide v17

    .line 45
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    move-result-wide v19

    .line 46
    const-string v3, "transform"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    const/16 v3, 0x10

    .line 47
    new-array v5, v3, [D

    const/4 v14, 0x0

    :goto_4
    if-ge v14, v3, :cond_11

    .line 48
    invoke-virtual {v0, v14}, Lorg/json/JSONArray;->getDouble(I)D

    move-result-wide v6

    aput-wide v6, v5, v14

    add-int/lit8 v14, v14, 0x1

    goto :goto_4

    :catch_0
    move-exception v0

    goto :goto_5

    .line 49
    :cond_11
    iget-object v0, v4, LC/d;->l:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lio/flutter/plugin/editing/k;

    move-object/from16 v21, v5

    .line 50
    invoke-virtual/range {v16 .. v21}, Lio/flutter/plugin/editing/k;->b(DD[D)V

    .line 51
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_d

    .line 52
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_d

    .line 53
    :pswitch_5
    :try_start_1
    check-cast v0, Lorg/json/JSONObject;

    .line 54
    const-string v5, "action"

    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 55
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_12

    .line 56
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_12

    .line 57
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 58
    invoke-virtual {v6, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_6

    :catch_1
    move-exception v0

    goto :goto_7

    :cond_12
    move-object v6, v15

    .line 59
    :goto_6
    iget-object v0, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v0, Lio/flutter/plugin/editing/k;

    .line 60
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->a:Lio/flutter/plugin/editing/m;

    .line 61
    iget-object v3, v0, Lio/flutter/plugin/editing/m;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 62
    iget-object v0, v0, Lio/flutter/plugin/editing/m;->a:Landroid/view/View;

    invoke-virtual {v3, v0, v5, v6}, Landroid/view/inputmethod/InputMethodManager;->sendAppPrivateCommand(Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 63
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_d

    .line 64
    :goto_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_d

    .line 65
    :pswitch_6
    iget-object v0, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v0, Lio/flutter/plugin/editing/k;

    .line 66
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->a:Lio/flutter/plugin/editing/m;

    iget-object v3, v0, Lio/flutter/plugin/editing/m;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 67
    iget-object v4, v0, Lio/flutter/plugin/editing/m;->a:Landroid/view/View;

    .line 68
    iget-object v5, v0, Lio/flutter/plugin/editing/m;->f:Lk1/o;

    if-eqz v5, :cond_13

    .line 69
    iget-object v5, v5, Lk1/o;->g:Lk1/p;

    iget v5, v5, Lk1/p;->a:I

    const/16 v6, 0xb

    if-eq v5, v6, :cond_14

    :cond_13
    const/4 v5, 0x0

    goto :goto_8

    .line 70
    :cond_14
    invoke-virtual {v0}, Lio/flutter/plugin/editing/m;->d()V

    .line 71
    invoke-virtual {v4}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    move-result-object v0

    const/4 v5, 0x0

    invoke-virtual {v3, v0, v5}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    goto :goto_9

    .line 72
    :goto_8
    invoke-virtual {v4}, Landroid/view/View;->requestFocus()Z

    .line 73
    invoke-virtual {v3, v4, v5}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 74
    :goto_9
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_d

    .line 75
    :pswitch_7
    iget-object v0, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v0, Lio/flutter/plugin/editing/k;

    .line 76
    iget-object v0, v0, Lio/flutter/plugin/editing/k;->a:Lio/flutter/plugin/editing/m;

    .line 77
    iget-object v3, v0, Lio/flutter/plugin/editing/m;->e:Lio/flutter/plugin/editing/l;

    .line 78
    iget v3, v3, Lio/flutter/plugin/editing/l;->a:I

    const/4 v4, 0x4

    if-ne v3, v4, :cond_15

    .line 79
    invoke-virtual {v0}, Lio/flutter/plugin/editing/m;->d()V

    goto :goto_a

    .line 80
    :cond_15
    iget-object v3, v0, Lio/flutter/plugin/editing/m;->a:Landroid/view/View;

    .line 81
    invoke-virtual {v0}, Lio/flutter/plugin/editing/m;->d()V

    .line 82
    iget-object v0, v0, Lio/flutter/plugin/editing/m;->b:Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v3}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    move-result-object v3

    const/4 v5, 0x0

    invoke-virtual {v0, v3, v5}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 83
    :goto_a
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_d

    :pswitch_8
    move/from16 v5, v25

    .line 84
    :try_start_2
    check-cast v0, Lorg/json/JSONArray;

    .line 85
    invoke-virtual {v0, v5}, Lorg/json/JSONArray;->getInt(I)I

    move-result v3

    .line 86
    invoke-virtual {v0, v14}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v0

    .line 87
    iget-object v4, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v4, Lio/flutter/plugin/editing/k;

    .line 88
    invoke-static {v0}, Lk1/o;->a(Lorg/json/JSONObject;)Lk1/o;

    move-result-object v0

    .line 89
    invoke-virtual {v4, v3, v0}, Lio/flutter/plugin/editing/k;->a(ILk1/o;)V

    .line 90
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_d

    :catch_2
    move-exception v0

    goto :goto_b

    :catch_3
    move-exception v0

    .line 91
    :goto_b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_d

    .line 92
    :pswitch_9
    :try_start_3
    check-cast v0, Lorg/json/JSONObject;

    .line 93
    iget-object v3, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/editing/k;

    .line 94
    invoke-static {v0}, Lk1/q;->a(Lorg/json/JSONObject;)Lk1/q;

    move-result-object v0

    invoke-virtual {v3, v0}, Lio/flutter/plugin/editing/k;->c(Lk1/q;)V

    .line 95
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_4

    goto :goto_d

    :catch_4
    move-exception v0

    .line 96
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_d

    .line 97
    :pswitch_a
    :try_start_4
    check-cast v0, Lorg/json/JSONObject;

    .line 98
    const-string v3, "platformViewId"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v3

    .line 99
    const-string v5, "usesVirtualDisplay"

    const/4 v6, 0x0

    .line 100
    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    .line 101
    iget-object v4, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v4, Lio/flutter/plugin/editing/k;

    .line 102
    iget-object v4, v4, Lio/flutter/plugin/editing/k;->a:Lio/flutter/plugin/editing/m;

    .line 103
    iget-object v5, v4, Lio/flutter/plugin/editing/m;->a:Landroid/view/View;

    if-eqz v0, :cond_16

    .line 104
    invoke-virtual {v5}, Landroid/view/View;->requestFocus()Z

    .line 105
    new-instance v0, Lio/flutter/plugin/editing/l;

    const/4 v6, 0x3

    invoke-direct {v0, v6, v3}, Lio/flutter/plugin/editing/l;-><init>(II)V

    iput-object v0, v4, Lio/flutter/plugin/editing/m;->e:Lio/flutter/plugin/editing/l;

    .line 106
    iget-object v0, v4, Lio/flutter/plugin/editing/m;->b:Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v0, v5}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    const/4 v5, 0x0

    .line 107
    iput-boolean v5, v4, Lio/flutter/plugin/editing/m;->i:Z

    goto :goto_c

    .line 108
    :cond_16
    new-instance v0, Lio/flutter/plugin/editing/l;

    const/4 v5, 0x4

    invoke-direct {v0, v5, v3}, Lio/flutter/plugin/editing/l;-><init>(II)V

    iput-object v0, v4, Lio/flutter/plugin/editing/m;->e:Lio/flutter/plugin/editing/l;

    .line 109
    iput-object v15, v4, Lio/flutter/plugin/editing/m;->j:Landroid/view/inputmethod/InputConnection;

    .line 110
    :goto_c
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_5

    goto :goto_d

    :catch_5
    move-exception v0

    .line 111
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_d
    return-void

    .line 112
    :pswitch_b
    iget-object v3, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v3, Le1/b;

    .line 113
    iget-object v4, v3, Le1/b;->k:Ljava/lang/Object;

    check-cast v4, Lio/flutter/plugin/editing/i;

    if-nez v4, :cond_17

    goto :goto_e

    .line 114
    :cond_17
    iget-object v4, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    .line 115
    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 116
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "SpellCheck.initiateSpellCheck"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_18

    .line 117
    invoke-virtual {v2}, Lk1/k;->b()V

    goto :goto_e

    .line 118
    :cond_18
    :try_start_5
    check-cast v0, Ljava/util/ArrayList;

    const/4 v5, 0x0

    .line 119
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 120
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 121
    iget-object v3, v3, Le1/b;->k:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/editing/i;

    .line 122
    invoke-virtual {v3, v4, v0, v2}, Lio/flutter/plugin/editing/i;->a(Ljava/lang/String;Ljava/lang/String;Lk1/k;)V
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_6

    goto :goto_e

    :catch_6
    move-exception v0

    .line 123
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_e
    return-void

    .line 124
    :pswitch_c
    invoke-direct/range {p0 .. p2}, Le1/b;->q(Ll1/n;Lk1/k;)V

    return-void

    :pswitch_d
    invoke-direct/range {p0 .. p2}, Le1/b;->p(Ll1/n;Lk1/k;)V

    return-void

    .line 125
    :pswitch_e
    iget-object v3, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v3, Lk1/l;

    iget-object v4, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    .line 126
    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 127
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "get"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1a

    const-string v5, "put"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_19

    .line 128
    invoke-virtual {v2}, Lk1/k;->b()V

    goto :goto_10

    .line 129
    :cond_19
    check-cast v0, [B

    .line 130
    iput-object v0, v3, Lk1/l;->b:[B

    .line 131
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto :goto_10

    .line 132
    :cond_1a
    iput-boolean v14, v3, Lk1/l;->f:Z

    .line 133
    iget-boolean v0, v3, Lk1/l;->e:Z

    if-nez v0, :cond_1c

    .line 134
    iget-boolean v0, v3, Lk1/l;->a:Z

    if-nez v0, :cond_1b

    goto :goto_f

    .line 135
    :cond_1b
    iput-object v2, v3, Lk1/l;->d:Lk1/k;

    goto :goto_10

    .line 136
    :cond_1c
    :goto_f
    iget-object v0, v3, Lk1/l;->b:[B

    .line 137
    invoke-static {v0}, Lk1/l;->a([B)Ljava/util/HashMap;

    move-result-object v0

    .line 138
    invoke-virtual {v2, v0}, Lk1/k;->d(Ljava/lang/Object;)V

    :goto_10
    return-void

    .line 139
    :pswitch_f
    iget-object v3, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v3, LC/d;

    .line 140
    iget-object v4, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v4, Lo1/a;

    if-nez v4, :cond_1d

    goto :goto_11

    .line 141
    :cond_1d
    iget-object v4, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    .line 142
    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 143
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v5, "ProcessText.processTextAction"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1f

    const-string v0, "ProcessText.queryTextActions"

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1e

    .line 144
    invoke-virtual {v2}, Lk1/k;->b()V

    goto :goto_11

    .line 145
    :cond_1e
    :try_start_6
    iget-object v0, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v0, Lo1/a;

    .line 146
    invoke-virtual {v0}, Lo1/a;->b()Ljava/util/HashMap;

    move-result-object v0

    .line 147
    invoke-virtual {v2, v0}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_7

    goto :goto_11

    :catch_7
    move-exception v0

    .line 148
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_11

    .line 149
    :cond_1f
    :try_start_7
    check-cast v0, Ljava/util/ArrayList;

    const/4 v5, 0x0

    .line 150
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 151
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 152
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 153
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lo1/a;

    .line 154
    invoke-virtual {v3, v4, v5, v0, v2}, Lo1/a;->a(Ljava/lang/String;Ljava/lang/String;ZLk1/k;)V
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_8

    goto :goto_11

    :catch_8
    move-exception v0

    .line 155
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_11
    return-void

    .line 156
    :pswitch_10
    iget-object v3, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v3, LC/d;

    .line 157
    iget-object v10, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v10, Lio/flutter/plugin/platform/n;

    if-nez v10, :cond_20

    goto/16 :goto_16

    .line 158
    :cond_20
    iget-object v10, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v10, Ljava/lang/String;

    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 159
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    move-result v11

    sparse-switch v11, :sswitch_data_1

    :goto_12
    const/16 v16, -0x1

    goto :goto_13

    :sswitch_a
    const-string v4, "dispose"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_21

    goto :goto_12

    :cond_21
    const/16 v16, 0x5

    goto :goto_13

    :sswitch_b
    const-string v4, "isSurfaceControlEnabled"

    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_22

    goto :goto_12

    :cond_22
    const/16 v16, 0x4

    goto :goto_13

    :sswitch_c
    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_23

    goto :goto_12

    :cond_23
    const/16 v16, 0x3

    goto :goto_13

    :sswitch_d
    invoke-virtual {v10, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_24

    goto :goto_12

    :cond_24
    move/from16 v16, v13

    goto :goto_13

    :sswitch_e
    invoke-virtual {v10, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_25

    goto :goto_12

    :cond_25
    move/from16 v16, v14

    goto :goto_13

    :sswitch_f
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_26

    goto :goto_12

    :cond_26
    const/16 v16, 0x0

    :goto_13
    packed-switch v16, :pswitch_data_2

    .line 160
    invoke-virtual {v2}, Lk1/k;->b()V

    goto/16 :goto_16

    .line 161
    :pswitch_11
    check-cast v0, Ljava/util/Map;

    .line 162
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 163
    :try_start_8
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 164
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/n;->I(I)V

    .line 165
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/IllegalStateException; {:try_start_8 .. :try_end_8} :catch_9

    goto/16 :goto_16

    :catch_9
    move-exception v0

    .line 166
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 167
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_16

    .line 168
    :pswitch_12
    iget-object v0, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v0, Lio/flutter/plugin/platform/n;

    .line 169
    iget-object v0, v0, Lio/flutter/plugin/platform/n;->k:Ljava/lang/Object;

    check-cast v0, Lio/flutter/plugin/platform/q;

    .line 170
    iget-object v0, v0, Lio/flutter/plugin/platform/q;->n:Lio/flutter/embedding/engine/FlutterJNI;

    if-nez v0, :cond_27

    const/4 v14, 0x0

    goto :goto_14

    .line 171
    :cond_27
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->IsSurfaceControlEnabled()Z

    move-result v14

    .line 172
    :goto_14
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v2, v0}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_16

    .line 173
    :pswitch_13
    check-cast v0, Ljava/util/Map;

    .line 174
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 175
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 176
    :try_start_9
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 177
    invoke-virtual {v3, v4, v0}, Lio/flutter/plugin/platform/n;->m(II)V

    .line 178
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_9
    .catch Ljava/lang/IllegalStateException; {:try_start_9 .. :try_end_9} :catch_a

    goto/16 :goto_16

    :catch_a
    move-exception v0

    .line 179
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 180
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_16

    .line 181
    :pswitch_14
    check-cast v0, Ljava/util/List;

    .line 182
    new-instance v26, Lk1/h;

    const/4 v5, 0x0

    .line 183
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v27

    .line 184
    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v28, v4

    check-cast v28, Ljava/lang/Number;

    .line 185
    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v29, v4

    check-cast v29, Ljava/lang/Number;

    const/4 v5, 0x3

    .line 186
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v30

    const/4 v4, 0x4

    .line 187
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v31

    const/4 v4, 0x5

    .line 188
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v32

    const/4 v4, 0x6

    .line 189
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v33

    const/4 v4, 0x7

    .line 190
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v34

    const/16 v5, 0x8

    .line 191
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v35

    const/16 v4, 0x9

    .line 192
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    const/16 v5, 0xa

    .line 193
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    double-to-float v5, v5

    const/16 v6, 0xb

    .line 194
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v38

    const/16 v6, 0xc

    .line 195
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v39

    const/16 v6, 0xd

    .line 196
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v40

    const/16 v6, 0xe

    .line 197
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v41

    const/16 v6, 0xf

    .line 198
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v42

    move/from16 v36, v4

    move/from16 v37, v5

    invoke-direct/range {v26 .. v43}, Lk1/h;-><init>(ILjava/lang/Number;Ljava/lang/Number;IILjava/lang/Object;Ljava/lang/Object;IIFFIIIIJ)V

    move-object/from16 v0, v26

    .line 199
    :try_start_a
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 200
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/n;->v(Lk1/h;)V

    .line 201
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_a
    .catch Ljava/lang/IllegalStateException; {:try_start_a .. :try_end_a} :catch_b

    goto/16 :goto_16

    :catch_b
    move-exception v0

    .line 202
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 203
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_16

    .line 204
    :pswitch_15
    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 205
    :try_start_b
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 206
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/n;->y(I)V

    .line 207
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_b
    .catch Ljava/lang/IllegalStateException; {:try_start_b .. :try_end_b} :catch_c

    goto :goto_16

    :catch_c
    move-exception v0

    .line 208
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 209
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_16

    .line 210
    :pswitch_16
    check-cast v0, Ljava/util/Map;

    .line 211
    const-string v4, "params"

    invoke-interface {v0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_28

    .line 212
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [B

    invoke-static {v4}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v4

    move-object/from16 v29, v4

    goto :goto_15

    :cond_28
    move-object/from16 v29, v15

    .line 213
    :goto_15
    :try_start_c
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v17

    const-string v4, "viewType"

    .line 214
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v18, v4

    check-cast v18, Ljava/lang/String;

    .line 215
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v27

    .line 216
    new-instance v16, Lk1/g;

    const-wide/16 v25, 0x0

    const/16 v28, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    invoke-direct/range {v16 .. v29}, Lk1/g;-><init>(ILjava/lang/String;DDDDIILjava/nio/ByteBuffer;)V

    move-object/from16 v0, v16

    .line 217
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 218
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/n;->b(Lk1/g;)V

    .line 219
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_c
    .catch Ljava/lang/IllegalStateException; {:try_start_c .. :try_end_c} :catch_d

    goto :goto_16

    :catch_d
    move-exception v0

    .line 220
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 221
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_16
    return-void

    .line 222
    :pswitch_17
    iget-object v3, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v3, LC/d;

    .line 223
    iget-object v13, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v13, Lk1/j;

    if-nez v13, :cond_29

    goto/16 :goto_1f

    .line 224
    :cond_29
    iget-object v13, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 225
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    move-result v27

    sparse-switch v27, :sswitch_data_2

    :goto_17
    const/16 v16, -0x1

    goto/16 :goto_18

    :sswitch_10
    const-string v4, "dispose"

    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2a

    goto :goto_17

    :cond_2a
    const/16 v16, 0x7

    goto :goto_18

    :sswitch_11
    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2b

    goto :goto_17

    :cond_2b
    const/16 v16, 0x6

    goto :goto_18

    :sswitch_12
    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2c

    goto :goto_17

    :cond_2c
    const/16 v16, 0x5

    goto :goto_18

    :sswitch_13
    const-string v4, "synchronizeToNativeViewHierarchy"

    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2d

    goto :goto_17

    :cond_2d
    const/16 v16, 0x4

    goto :goto_18

    :sswitch_14
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2e

    goto :goto_17

    :cond_2e
    const/16 v16, 0x3

    goto :goto_18

    :sswitch_15
    const-string v4, "resize"

    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2f

    goto :goto_17

    :cond_2f
    const/16 v16, 0x2

    goto :goto_18

    :sswitch_16
    const-string v4, "offset"

    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_30

    goto :goto_17

    :cond_30
    move/from16 v16, v14

    goto :goto_18

    :sswitch_17
    invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_31

    goto :goto_17

    :cond_31
    const/16 v16, 0x0

    .line 226
    :goto_18
    const-string v4, "left"

    const-string v5, "top"

    packed-switch v16, :pswitch_data_3

    invoke-virtual {v2}, Lk1/k;->b()V

    goto/16 :goto_1f

    .line 227
    :pswitch_18
    check-cast v0, Ljava/util/Map;

    .line 228
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 229
    :try_start_d
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 230
    invoke-interface {v3, v0}, Lk1/j;->I(I)V

    .line 231
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_d
    .catch Ljava/lang/IllegalStateException; {:try_start_d .. :try_end_d} :catch_e

    goto/16 :goto_1f

    :catch_e
    move-exception v0

    .line 232
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 233
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_1f

    .line 234
    :pswitch_19
    check-cast v0, Ljava/util/Map;

    .line 235
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 236
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 237
    :try_start_e
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 238
    invoke-interface {v3, v4, v0}, Lk1/j;->m(II)V

    .line 239
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_e
    .catch Ljava/lang/IllegalStateException; {:try_start_e .. :try_end_e} :catch_f

    goto/16 :goto_1f

    :catch_f
    move-exception v0

    .line 240
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 241
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_1f

    .line 242
    :pswitch_1a
    check-cast v0, Ljava/util/List;

    .line 243
    new-instance v27, Lk1/h;

    const/4 v6, 0x0

    .line 244
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v28

    .line 245
    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v29, v4

    check-cast v29, Ljava/lang/Number;

    const/4 v7, 0x2

    .line 246
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v30, v4

    check-cast v30, Ljava/lang/Number;

    const/4 v5, 0x3

    .line 247
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v31

    const/4 v4, 0x4

    .line 248
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v32

    const/4 v4, 0x5

    .line 249
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v33

    const/4 v4, 0x6

    .line 250
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v34

    const/4 v4, 0x7

    .line 251
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v35

    const/16 v5, 0x8

    .line 252
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v36

    const/16 v4, 0x9

    .line 253
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    double-to-float v4, v4

    const/16 v5, 0xa

    .line 254
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    double-to-float v5, v5

    const/16 v6, 0xb

    .line 255
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v39

    const/16 v6, 0xc

    .line 256
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v40

    const/16 v6, 0xd

    .line 257
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v41

    const/16 v6, 0xe

    .line 258
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v42

    const/16 v6, 0xf

    .line 259
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v43

    move/from16 v37, v4

    move/from16 v38, v5

    invoke-direct/range {v27 .. v44}, Lk1/h;-><init>(ILjava/lang/Number;Ljava/lang/Number;IILjava/lang/Object;Ljava/lang/Object;IIFFIIIIJ)V

    move-object/from16 v0, v27

    .line 260
    :try_start_f
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 261
    invoke-interface {v3, v0}, Lk1/j;->v(Lk1/h;)V

    .line 262
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_f
    .catch Ljava/lang/IllegalStateException; {:try_start_f .. :try_end_f} :catch_10

    goto/16 :goto_1f

    :catch_10
    move-exception v0

    .line 263
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 264
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_1f

    .line 265
    :pswitch_1b
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 266
    :try_start_10
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 267
    invoke-interface {v3, v0}, Lk1/j;->h(Z)V

    .line 268
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_10
    .catch Ljava/lang/IllegalStateException; {:try_start_10 .. :try_end_10} :catch_11

    goto/16 :goto_1f

    :catch_11
    move-exception v0

    .line 269
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 270
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_1f

    .line 271
    :pswitch_1c
    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 272
    :try_start_11
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 273
    invoke-interface {v3, v0}, Lk1/j;->y(I)V

    .line 274
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_11
    .catch Ljava/lang/IllegalStateException; {:try_start_11 .. :try_end_11} :catch_12

    goto/16 :goto_1f

    :catch_12
    move-exception v0

    .line 275
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 276
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_1f

    .line 277
    :pswitch_1d
    check-cast v0, Ljava/util/Map;

    .line 278
    new-instance v19, Lk1/i;

    .line 279
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v20

    .line 280
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v21

    .line 281
    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v23

    invoke-direct/range {v19 .. v24}, Lk1/i;-><init>(IDD)V

    move-object/from16 v0, v19

    .line 282
    :try_start_12
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 283
    new-instance v4, LE/w;

    const/4 v5, 0x7

    invoke-direct {v4, v2, v5}, LE/w;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v3, v0, v4}, Lk1/j;->N(Lk1/i;LE/w;)V
    :try_end_12
    .catch Ljava/lang/IllegalStateException; {:try_start_12 .. :try_end_12} :catch_13

    goto/16 :goto_1f

    :catch_13
    move-exception v0

    .line 284
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 285
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_1f

    .line 286
    :pswitch_1e
    check-cast v0, Ljava/util/Map;

    .line 287
    :try_start_13
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    move-object/from16 v16, v3

    check-cast v16, Lk1/j;

    .line 288
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v17

    .line 289
    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v18

    .line 290
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v20

    .line 291
    invoke-interface/range {v16 .. v21}, Lk1/j;->l(IDD)V

    .line 292
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_13
    .catch Ljava/lang/IllegalStateException; {:try_start_13 .. :try_end_13} :catch_14

    goto/16 :goto_1f

    :catch_14
    move-exception v0

    .line 293
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 294
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :pswitch_1f
    const/4 v6, 0x0

    const/4 v7, 0x2

    .line 295
    const-string v13, "hybridFallback"

    check-cast v0, Ljava/util/Map;

    .line 296
    const-string v6, "hybrid"

    invoke-interface {v0, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_32

    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_32

    move v6, v14

    goto :goto_19

    :cond_32
    const/4 v6, 0x0

    .line 297
    :goto_19
    const-string v7, "params"

    invoke-interface {v0, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_33

    .line 298
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [B

    invoke-static {v7}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v7

    move-object/from16 v40, v7

    goto :goto_1a

    :cond_33
    move-object/from16 v40, v15

    .line 299
    :goto_1a
    :try_start_14
    iget-object v7, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v7, Lk1/j;

    .line 300
    invoke-interface {v7}, Lk1/j;->M()Z

    move-result v7
    :try_end_14
    .catch Ljava/lang/IllegalStateException; {:try_start_14 .. :try_end_14} :catch_15

    const-string v14, "viewType"

    if-eqz v7, :cond_34

    .line 301
    :try_start_15
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v28

    .line 302
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v29, v4

    check-cast v29, Ljava/lang/String;

    .line 303
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v38

    .line 304
    new-instance v27, Lk1/g;

    const-wide/16 v36, 0x0

    const/16 v39, 0x0

    const-wide/16 v30, 0x0

    const-wide/16 v32, 0x0

    const-wide/16 v34, 0x0

    invoke-direct/range {v27 .. v40}, Lk1/g;-><init>(ILjava/lang/String;DDDDIILjava/nio/ByteBuffer;)V

    move-object/from16 v0, v27

    .line 305
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 306
    invoke-interface {v3, v0}, Lk1/j;->F(Lk1/g;)V

    .line 307
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_1f

    :catch_15
    move-exception v0

    goto/16 :goto_1e

    :cond_34
    if-eqz v6, :cond_35

    .line 308
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v28

    .line 309
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v29, v4

    check-cast v29, Ljava/lang/String;

    .line 310
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v38

    .line 311
    new-instance v27, Lk1/g;

    const-wide/16 v36, 0x0

    const/16 v39, 0x3

    const-wide/16 v30, 0x0

    const-wide/16 v32, 0x0

    const-wide/16 v34, 0x0

    invoke-direct/range {v27 .. v40}, Lk1/g;-><init>(ILjava/lang/String;DDDDIILjava/nio/ByteBuffer;)V

    move-object/from16 v0, v27

    .line 312
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 313
    invoke-interface {v3, v0}, Lk1/j;->r(Lk1/g;)V

    .line 314
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto/16 :goto_1f

    .line 315
    :cond_35
    invoke-interface {v0, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_36

    .line 316
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_36

    const/16 v25, 0x1

    goto :goto_1b

    :cond_36
    const/16 v25, 0x0

    .line 317
    :goto_1b
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v28

    .line 318
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v29, v6

    check-cast v29, Ljava/lang/String;

    .line 319
    invoke-interface {v0, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    const-wide/16 v7, 0x0

    if-eqz v6, :cond_37

    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    move-wide/from16 v30, v5

    goto :goto_1c

    :cond_37
    move-wide/from16 v30, v7

    .line 320
    :goto_1c
    invoke-interface {v0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_38

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    :cond_38
    move-wide/from16 v32, v7

    .line 321
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v34

    .line 322
    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v36

    .line 323
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v38

    .line 324
    new-instance v27, Lk1/g;

    if-eqz v25, :cond_39

    const/16 v39, 0x2

    goto :goto_1d

    :cond_39
    const/16 v39, 0x1

    .line 325
    :goto_1d
    invoke-direct/range {v27 .. v40}, Lk1/g;-><init>(ILjava/lang/String;DDDDIILjava/nio/ByteBuffer;)V

    move-object/from16 v0, v27

    .line 326
    iget-object v3, v3, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Lk1/j;

    .line 327
    invoke-interface {v3, v0}, Lk1/j;->K(Lk1/g;)J

    move-result-wide v3

    const-wide/16 v5, -0x2

    cmp-long v0, v3, v5

    if-nez v0, :cond_3b

    if-eqz v25, :cond_3a

    .line 328
    invoke-virtual {v2, v15}, Lk1/k;->d(Ljava/lang/Object;)V

    goto :goto_1f

    .line 329
    :cond_3a
    new-instance v0, Ljava/lang/AssertionError;

    const-string v3, "Platform view attempted to fall back to hybrid mode when not requested."

    invoke-direct {v0, v3}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    .line 330
    :cond_3b
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, v0}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_15
    .catch Ljava/lang/IllegalStateException; {:try_start_15 .. :try_end_15} :catch_15

    goto :goto_1f

    .line 331
    :goto_1e
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 332
    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_1f
    return-void

    .line 333
    :pswitch_20
    invoke-direct/range {p0 .. p2}, Le1/b;->o(Ll1/n;Lk1/k;)V

    return-void

    .line 334
    :pswitch_21
    const-string v3, "Error when setting cursors: "

    iget-object v4, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v4, Le1/b;

    .line 335
    iget-object v5, v4, Le1/b;->k:Ljava/lang/Object;

    check-cast v5, Le1/b;

    if-nez v5, :cond_3c

    goto :goto_21

    .line 336
    :cond_3c
    iget-object v5, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    .line 337
    :try_start_16
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6

    const v7, -0x4de8d908

    if-eq v6, v7, :cond_3d

    goto :goto_21

    :cond_3d
    const-string v6, "activateSystemCursor"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3e

    .line 338
    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    .line 339
    const-string v5, "kind"

    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_16

    .line 340
    :try_start_17
    iget-object v4, v4, Le1/b;->k:Ljava/lang/Object;

    check-cast v4, Le1/b;

    .line 341
    invoke-virtual {v4, v0}, Le1/b;->g(Ljava/lang/String;)V
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_17

    .line 342
    :try_start_18
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v0}, Lk1/k;->d(Ljava/lang/Object;)V

    goto :goto_21

    :catch_16
    move-exception v0

    goto :goto_20

    :catch_17
    move-exception v0

    .line 343
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_16

    goto :goto_21

    .line 344
    :goto_20
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Unhandled error: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_3e
    :goto_21
    return-void

    .line 345
    :pswitch_22
    const-string v3, "locale"

    iget-object v4, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v4, LC/d;

    .line 346
    iget-object v5, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v5, Le1/b;

    if-nez v5, :cond_3f

    goto :goto_24

    .line 347
    :cond_3f
    iget-object v5, v0, Ll1/n;->j:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    .line 348
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "Localization.getStringResource"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_40

    .line 349
    invoke-virtual {v2}, Lk1/k;->b()V

    goto :goto_24

    .line 350
    :cond_40
    iget-object v0, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 351
    check-cast v0, Lorg/json/JSONObject;

    .line 352
    :try_start_19
    const-string v5, "key"

    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 353
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_41

    .line 354
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_22

    :catch_18
    move-exception v0

    goto :goto_23

    :cond_41
    move-object v0, v15

    .line 355
    :goto_22
    iget-object v3, v4, LC/d;->l:Ljava/lang/Object;

    check-cast v3, Le1/b;

    .line 356
    invoke-virtual {v3, v5, v0}, Le1/b;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lk1/k;->d(Ljava/lang/Object;)V
    :try_end_19
    .catch Lorg/json/JSONException; {:try_start_19 .. :try_end_19} :catch_18

    goto :goto_24

    .line 357
    :goto_23
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v12, v0, v15}, Lk1/k;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_24
    return-void

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_22
        :pswitch_21
        :pswitch_0
        :pswitch_20
        :pswitch_17
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_c
        :pswitch_0
        :pswitch_b
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x6a0a6d0c -> :sswitch_9
        -0x3c861a16 -> :sswitch_8
        -0x23d2364 -> :sswitch_7
        0x101f2613 -> :sswitch_6
        0x102423ce -> :sswitch_5
        0x26b1e570 -> :sswitch_4
        0x47cf0f0b -> :sswitch_3
        0x66f8a3d9 -> :sswitch_2
        0x71834287 -> :sswitch_1
        0x7df775f0 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x509a5f04 -> :sswitch_f
        -0x2d106975 -> :sswitch_e
        0x696df3f -> :sswitch_d
        0x2261393d -> :sswitch_c
        0x2cc8f227 -> :sswitch_b
        0x63a5261f -> :sswitch_a
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        -0x509a5f04 -> :sswitch_17
        -0x3cc89b6d -> :sswitch_16
        -0x37b2634c -> :sswitch_15
        -0x2d106975 -> :sswitch_14
        -0x126acbb2 -> :sswitch_13
        0x696df3f -> :sswitch_12
        0x2261393d -> :sswitch_11
        0x63a5261f -> :sswitch_10
    .end sparse-switch

    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
    .end packed-switch
.end method

.method public k(Ljava/nio/ByteBuffer;LT/A;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    invoke-static {p1}, LK0/o;->f(Ljava/nio/ByteBuffer;)Landroid/graphics/ImageDecoder$Source;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    new-instance p2, Le1/a;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Le1/a;-><init>(Le1/b;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, LK0/o;->e(Landroid/graphics/ImageDecoder$Source;Le1/a;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    const-string p2, "FlutterImageDecoderImplDefault"

    .line 17
    .line 18
    const-string v0, "Failed to decode image"

    .line 19
    .line 20
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method public l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lm1/a;

    .line 4
    .line 5
    iget-object v1, v0, Lm1/a;->b:Landroid/content/Context;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-static {p2}, Lm1/a;->a(Ljava/lang/String;)Ljava/util/Locale;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance v1, Landroid/content/res/Configuration;

    .line 14
    .line 15
    iget-object v2, v0, Lm1/a;->b:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-direct {v1, v2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p2}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, v0, Lm1/a;->b:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {p2, v1}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :cond_0
    iget-object p2, v0, Lm1/a;->b:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v2, "string"

    .line 48
    .line 49
    invoke-virtual {v0, p1, v2, p2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_1
    const/4 p1, 0x0

    .line 65
    return-object p1
.end method

.method public m(JI)V
    .locals 9

    .line 1
    iget-object v0, p0, Le1/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ll0/d;

    .line 4
    .line 5
    const/16 v1, 0x5031

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, " not supported"

    .line 9
    .line 10
    if-eq p3, v1, :cond_13

    .line 11
    .line 12
    const/16 v1, 0x5032

    .line 13
    .line 14
    const-wide/16 v4, 0x1

    .line 15
    .line 16
    if-eq p3, v1, :cond_11

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v6, 0x3

    .line 20
    const/4 v7, 0x2

    .line 21
    const/4 v8, 0x1

    .line 22
    sparse-switch p3, :sswitch_data_0

    .line 23
    .line 24
    .line 25
    const/4 v1, -0x1

    .line 26
    packed-switch p3, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    goto/16 :goto_0

    .line 30
    .line 31
    :pswitch_0
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 32
    .line 33
    .line 34
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 35
    .line 36
    long-to-int p1, p1

    .line 37
    iput p1, p3, Ll0/c;->D:I

    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 41
    .line 42
    .line 43
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 44
    .line 45
    long-to-int p1, p1

    .line 46
    iput p1, p3, Ll0/c;->C:I

    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_2
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 50
    .line 51
    .line 52
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 53
    .line 54
    iput-boolean v8, p3, Ll0/c;->y:Z

    .line 55
    .line 56
    long-to-int p1, p1

    .line 57
    invoke-static {p1}, Lo/f;->f(I)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eq p1, v1, :cond_14

    .line 62
    .line 63
    iget-object p2, v0, Ll0/d;->w:Ll0/c;

    .line 64
    .line 65
    iput p1, p2, Ll0/c;->z:I

    .line 66
    .line 67
    return-void

    .line 68
    :pswitch_3
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 69
    .line 70
    .line 71
    long-to-int p1, p1

    .line 72
    invoke-static {p1}, Lo/f;->g(I)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eq p1, v1, :cond_14

    .line 77
    .line 78
    iget-object p2, v0, Ll0/d;->w:Ll0/c;

    .line 79
    .line 80
    iput p1, p2, Ll0/c;->A:I

    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_4
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 84
    .line 85
    .line 86
    long-to-int p1, p1

    .line 87
    if-eq p1, v8, :cond_1

    .line 88
    .line 89
    if-eq p1, v7, :cond_0

    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_0
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 94
    .line 95
    iput v8, p1, Ll0/c;->B:I

    .line 96
    .line 97
    return-void

    .line 98
    :cond_1
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 99
    .line 100
    iput v7, p1, Ll0/c;->B:I

    .line 101
    .line 102
    return-void

    .line 103
    :sswitch_0
    iput-wide p1, v0, Ll0/d;->t:J

    .line 104
    .line 105
    return-void

    .line 106
    :sswitch_1
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 107
    .line 108
    .line 109
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 110
    .line 111
    long-to-int p1, p1

    .line 112
    iput p1, p3, Ll0/c;->e:I

    .line 113
    .line 114
    return-void

    .line 115
    :sswitch_2
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 116
    .line 117
    .line 118
    long-to-int p1, p1

    .line 119
    if-eqz p1, :cond_5

    .line 120
    .line 121
    if-eq p1, v8, :cond_4

    .line 122
    .line 123
    if-eq p1, v7, :cond_3

    .line 124
    .line 125
    if-eq p1, v6, :cond_2

    .line 126
    .line 127
    goto/16 :goto_0

    .line 128
    .line 129
    :cond_2
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 130
    .line 131
    iput v6, p1, Ll0/c;->s:I

    .line 132
    .line 133
    return-void

    .line 134
    :cond_3
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 135
    .line 136
    iput v7, p1, Ll0/c;->s:I

    .line 137
    .line 138
    return-void

    .line 139
    :cond_4
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 140
    .line 141
    iput v8, p1, Ll0/c;->s:I

    .line 142
    .line 143
    return-void

    .line 144
    :cond_5
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 145
    .line 146
    iput v1, p1, Ll0/c;->s:I

    .line 147
    .line 148
    return-void

    .line 149
    :sswitch_3
    iput-wide p1, v0, Ll0/d;->T:J

    .line 150
    .line 151
    return-void

    .line 152
    :sswitch_4
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 153
    .line 154
    .line 155
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 156
    .line 157
    long-to-int p1, p1

    .line 158
    iput p1, p3, Ll0/c;->Q:I

    .line 159
    .line 160
    return-void

    .line 161
    :sswitch_5
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 162
    .line 163
    .line 164
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 165
    .line 166
    iput-wide p1, p3, Ll0/c;->T:J

    .line 167
    .line 168
    return-void

    .line 169
    :sswitch_6
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 170
    .line 171
    .line 172
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 173
    .line 174
    iput-wide p1, p3, Ll0/c;->S:J

    .line 175
    .line 176
    return-void

    .line 177
    :sswitch_7
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 178
    .line 179
    .line 180
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 181
    .line 182
    long-to-int p1, p1

    .line 183
    iput p1, p3, Ll0/c;->f:I

    .line 184
    .line 185
    return-void

    .line 186
    :sswitch_8
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 187
    .line 188
    .line 189
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 190
    .line 191
    iput-boolean v8, p3, Ll0/c;->y:Z

    .line 192
    .line 193
    long-to-int p1, p1

    .line 194
    iput p1, p3, Ll0/c;->o:I

    .line 195
    .line 196
    return-void

    .line 197
    :sswitch_9
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 198
    .line 199
    .line 200
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 201
    .line 202
    cmp-long p1, p1, v4

    .line 203
    .line 204
    if-nez p1, :cond_6

    .line 205
    .line 206
    move v1, v8

    .line 207
    :cond_6
    iput-boolean v1, p3, Ll0/c;->V:Z

    .line 208
    .line 209
    return-void

    .line 210
    :sswitch_a
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 211
    .line 212
    .line 213
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 214
    .line 215
    long-to-int p1, p1

    .line 216
    iput p1, p3, Ll0/c;->q:I

    .line 217
    .line 218
    return-void

    .line 219
    :sswitch_b
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 220
    .line 221
    .line 222
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 223
    .line 224
    long-to-int p1, p1

    .line 225
    iput p1, p3, Ll0/c;->r:I

    .line 226
    .line 227
    return-void

    .line 228
    :sswitch_c
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 229
    .line 230
    .line 231
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 232
    .line 233
    long-to-int p1, p1

    .line 234
    iput p1, p3, Ll0/c;->p:I

    .line 235
    .line 236
    return-void

    .line 237
    :sswitch_d
    long-to-int p1, p1

    .line 238
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 239
    .line 240
    .line 241
    if-eqz p1, :cond_a

    .line 242
    .line 243
    if-eq p1, v8, :cond_9

    .line 244
    .line 245
    if-eq p1, v6, :cond_8

    .line 246
    .line 247
    const/16 p2, 0xf

    .line 248
    .line 249
    if-eq p1, p2, :cond_7

    .line 250
    .line 251
    goto/16 :goto_0

    .line 252
    .line 253
    :cond_7
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 254
    .line 255
    iput v6, p1, Ll0/c;->x:I

    .line 256
    .line 257
    return-void

    .line 258
    :cond_8
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 259
    .line 260
    iput v8, p1, Ll0/c;->x:I

    .line 261
    .line 262
    return-void

    .line 263
    :cond_9
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 264
    .line 265
    iput v7, p1, Ll0/c;->x:I

    .line 266
    .line 267
    return-void

    .line 268
    :cond_a
    iget-object p1, v0, Ll0/d;->w:Ll0/c;

    .line 269
    .line 270
    iput v1, p1, Ll0/c;->x:I

    .line 271
    .line 272
    return-void

    .line 273
    :sswitch_e
    iget-wide v1, v0, Ll0/d;->s:J

    .line 274
    .line 275
    add-long/2addr p1, v1

    .line 276
    iput-wide p1, v0, Ll0/d;->z:J

    .line 277
    .line 278
    return-void

    .line 279
    :sswitch_f
    cmp-long p3, p1, v4

    .line 280
    .line 281
    if-nez p3, :cond_b

    .line 282
    .line 283
    goto/16 :goto_0

    .line 284
    .line 285
    :cond_b
    new-instance p3, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    const-string v0, "AESSettingsCipherMode "

    .line 288
    .line 289
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    invoke-static {v2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    throw p1

    .line 307
    :sswitch_10
    const-wide/16 v0, 0x5

    .line 308
    .line 309
    cmp-long p3, p1, v0

    .line 310
    .line 311
    if-nez p3, :cond_c

    .line 312
    .line 313
    goto/16 :goto_0

    .line 314
    .line 315
    :cond_c
    new-instance p3, Ljava/lang/StringBuilder;

    .line 316
    .line 317
    const-string v0, "ContentEncAlgo "

    .line 318
    .line 319
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    invoke-static {v2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    throw p1

    .line 337
    :sswitch_11
    cmp-long p3, p1, v4

    .line 338
    .line 339
    if-nez p3, :cond_d

    .line 340
    .line 341
    goto/16 :goto_0

    .line 342
    .line 343
    :cond_d
    new-instance p3, Ljava/lang/StringBuilder;

    .line 344
    .line 345
    const-string v0, "EBMLReadVersion "

    .line 346
    .line 347
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    invoke-static {v2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    throw p1

    .line 365
    :sswitch_12
    cmp-long p3, p1, v4

    .line 366
    .line 367
    if-ltz p3, :cond_e

    .line 368
    .line 369
    const-wide/16 v0, 0x2

    .line 370
    .line 371
    cmp-long p3, p1, v0

    .line 372
    .line 373
    if-gtz p3, :cond_e

    .line 374
    .line 375
    goto/16 :goto_0

    .line 376
    .line 377
    :cond_e
    new-instance p3, Ljava/lang/StringBuilder;

    .line 378
    .line 379
    const-string v0, "DocTypeReadVersion "

    .line 380
    .line 381
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    invoke-static {v2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    throw p1

    .line 399
    :sswitch_13
    const-wide/16 v0, 0x3

    .line 400
    .line 401
    cmp-long p3, p1, v0

    .line 402
    .line 403
    if-nez p3, :cond_f

    .line 404
    .line 405
    goto/16 :goto_0

    .line 406
    .line 407
    :cond_f
    new-instance p3, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    const-string v0, "ContentCompAlgo "

    .line 410
    .line 411
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    invoke-static {v2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    throw p1

    .line 429
    :sswitch_14
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 430
    .line 431
    .line 432
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 433
    .line 434
    long-to-int p1, p1

    .line 435
    iput p1, p3, Ll0/c;->g:I

    .line 436
    .line 437
    return-void

    .line 438
    :sswitch_15
    iput-boolean v8, v0, Ll0/d;->S:Z

    .line 439
    .line 440
    return-void

    .line 441
    :sswitch_16
    iget-boolean v1, v0, Ll0/d;->G:Z

    .line 442
    .line 443
    if-nez v1, :cond_14

    .line 444
    .line 445
    invoke-virtual {v0, p3}, Ll0/d;->b(I)V

    .line 446
    .line 447
    .line 448
    iget-object p3, v0, Ll0/d;->F:LE/B;

    .line 449
    .line 450
    invoke-virtual {p3, p1, p2}, LE/B;->b(J)V

    .line 451
    .line 452
    .line 453
    iput-boolean v8, v0, Ll0/d;->G:Z

    .line 454
    .line 455
    return-void

    .line 456
    :sswitch_17
    long-to-int p1, p1

    .line 457
    iput p1, v0, Ll0/d;->R:I

    .line 458
    .line 459
    return-void

    .line 460
    :sswitch_18
    invoke-virtual {v0, p1, p2}, Ll0/d;->l(J)J

    .line 461
    .line 462
    .line 463
    move-result-wide p1

    .line 464
    iput-wide p1, v0, Ll0/d;->D:J

    .line 465
    .line 466
    return-void

    .line 467
    :sswitch_19
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 468
    .line 469
    .line 470
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 471
    .line 472
    long-to-int p1, p1

    .line 473
    iput p1, p3, Ll0/c;->c:I

    .line 474
    .line 475
    return-void

    .line 476
    :sswitch_1a
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 477
    .line 478
    .line 479
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 480
    .line 481
    long-to-int p1, p1

    .line 482
    iput p1, p3, Ll0/c;->n:I

    .line 483
    .line 484
    return-void

    .line 485
    :sswitch_1b
    invoke-virtual {v0, p3}, Ll0/d;->b(I)V

    .line 486
    .line 487
    .line 488
    iget-object p3, v0, Ll0/d;->E:LE/B;

    .line 489
    .line 490
    invoke-virtual {v0, p1, p2}, Ll0/d;->l(J)J

    .line 491
    .line 492
    .line 493
    move-result-wide p1

    .line 494
    invoke-virtual {p3, p1, p2}, LE/B;->b(J)V

    .line 495
    .line 496
    .line 497
    return-void

    .line 498
    :sswitch_1c
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 499
    .line 500
    .line 501
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 502
    .line 503
    long-to-int p1, p1

    .line 504
    iput p1, p3, Ll0/c;->m:I

    .line 505
    .line 506
    return-void

    .line 507
    :sswitch_1d
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 508
    .line 509
    .line 510
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 511
    .line 512
    long-to-int p1, p1

    .line 513
    iput p1, p3, Ll0/c;->P:I

    .line 514
    .line 515
    return-void

    .line 516
    :sswitch_1e
    invoke-virtual {v0, p1, p2}, Ll0/d;->l(J)J

    .line 517
    .line 518
    .line 519
    move-result-wide p1

    .line 520
    iput-wide p1, v0, Ll0/d;->K:J

    .line 521
    .line 522
    return-void

    .line 523
    :sswitch_1f
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 524
    .line 525
    .line 526
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 527
    .line 528
    cmp-long p1, p1, v4

    .line 529
    .line 530
    if-nez p1, :cond_10

    .line 531
    .line 532
    move v1, v8

    .line 533
    :cond_10
    iput-boolean v1, p3, Ll0/c;->W:Z

    .line 534
    .line 535
    return-void

    .line 536
    :sswitch_20
    invoke-virtual {v0, p3}, Ll0/d;->d(I)V

    .line 537
    .line 538
    .line 539
    iget-object p3, v0, Ll0/d;->w:Ll0/c;

    .line 540
    .line 541
    long-to-int p1, p1

    .line 542
    iput p1, p3, Ll0/c;->d:I

    .line 543
    .line 544
    return-void

    .line 545
    :cond_11
    cmp-long p3, p1, v4

    .line 546
    .line 547
    if-nez p3, :cond_12

    .line 548
    .line 549
    goto :goto_0

    .line 550
    :cond_12
    new-instance p3, Ljava/lang/StringBuilder;

    .line 551
    .line 552
    const-string v0, "ContentEncodingScope "

    .line 553
    .line 554
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object p1

    .line 567
    invoke-static {v2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 568
    .line 569
    .line 570
    move-result-object p1

    .line 571
    throw p1

    .line 572
    :cond_13
    const-wide/16 v0, 0x0

    .line 573
    .line 574
    cmp-long p3, p1, v0

    .line 575
    .line 576
    if-nez p3, :cond_15

    .line 577
    .line 578
    :cond_14
    :goto_0
    return-void

    .line 579
    :cond_15
    new-instance p3, Ljava/lang/StringBuilder;

    .line 580
    .line 581
    const-string v0, "ContentEncodingOrder "

    .line 582
    .line 583
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {p3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 587
    .line 588
    .line 589
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object p1

    .line 596
    invoke-static {v2, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 597
    .line 598
    .line 599
    move-result-object p1

    .line 600
    throw p1

    .line 601
    :sswitch_data_0
    .sparse-switch
        0x83 -> :sswitch_20
        0x88 -> :sswitch_1f
        0x9b -> :sswitch_1e
        0x9f -> :sswitch_1d
        0xb0 -> :sswitch_1c
        0xb3 -> :sswitch_1b
        0xba -> :sswitch_1a
        0xd7 -> :sswitch_19
        0xe7 -> :sswitch_18
        0xee -> :sswitch_17
        0xf1 -> :sswitch_16
        0xfb -> :sswitch_15
        0x41e7 -> :sswitch_14
        0x4254 -> :sswitch_13
        0x4285 -> :sswitch_12
        0x42f7 -> :sswitch_11
        0x47e1 -> :sswitch_10
        0x47e8 -> :sswitch_f
        0x53ac -> :sswitch_e
        0x53b8 -> :sswitch_d
        0x54b0 -> :sswitch_c
        0x54b2 -> :sswitch_b
        0x54ba -> :sswitch_a
        0x55aa -> :sswitch_9
        0x55b2 -> :sswitch_8
        0x55ee -> :sswitch_7
        0x56aa -> :sswitch_6
        0x56bb -> :sswitch_5
        0x6264 -> :sswitch_4
        0x75a2 -> :sswitch_3
        0x7671 -> :sswitch_2
        0x23e383 -> :sswitch_1
        0x2ad7b1 -> :sswitch_0
    .end sparse-switch

    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    :pswitch_data_0
    .packed-switch 0x55b9
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
