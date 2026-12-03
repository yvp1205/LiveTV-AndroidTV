.class public final synthetic LA0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/r;
.implements LR0/d;
.implements Lr/c;
.implements Lio/flutter/view/i;
.implements Lt1/c;


# instance fields
.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LA0/a;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b([BI)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    :try_start_0
    invoke-static {p0, p1}, Le1/d;->l([BI)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Lo/D; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance p1, LD/d;

    .line 8
    .line 9
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    throw p1

    .line 13
    :catch_1
    move-exception v0

    .line 14
    new-instance v1, LD/d;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v3, "Could not decode image data with BitmapFactory. (data.length = "

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    array-length p0, p0

    .line 24
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p0, ", input length = "

    .line 28
    .line 29
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p0, ")"

    .line 36
    .line 37
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-direct {v1, p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v1
.end method


# virtual methods
.method public a()[LT/o;
    .locals 5

    .line 1
    iget v0, p0, LA0/a;->j:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    sparse-switch v0, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance v0, Lo0/d;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    new-array v2, v2, [LT/o;

    .line 14
    .line 15
    aput-object v0, v2, v1

    .line 16
    .line 17
    return-object v2

    .line 18
    :sswitch_0
    new-instance v0, Ln0/n;

    .line 19
    .line 20
    sget-object v3, Lq0/j;->i:Lk1/c;

    .line 21
    .line 22
    const/16 v4, 0x10

    .line 23
    .line 24
    invoke-direct {v0, v3, v4}, Ln0/n;-><init>(Lq0/j;I)V

    .line 25
    .line 26
    .line 27
    new-array v2, v2, [LT/o;

    .line 28
    .line 29
    aput-object v0, v2, v1

    .line 30
    .line 31
    return-object v2

    .line 32
    :sswitch_1
    new-instance v0, LZ/b;

    .line 33
    .line 34
    invoke-direct {v0}, LZ/b;-><init>()V

    .line 35
    .line 36
    .line 37
    new-array v2, v2, [LT/o;

    .line 38
    .line 39
    aput-object v0, v2, v1

    .line 40
    .line 41
    return-object v2

    .line 42
    :sswitch_2
    new-instance v0, LY/c;

    .line 43
    .line 44
    invoke-direct {v0}, LY/c;-><init>()V

    .line 45
    .line 46
    .line 47
    new-array v2, v2, [LT/o;

    .line 48
    .line 49
    aput-object v0, v2, v1

    .line 50
    .line 51
    return-object v2

    .line 52
    :sswitch_3
    new-instance v0, LU/a;

    .line 53
    .line 54
    invoke-direct {v0}, LU/a;-><init>()V

    .line 55
    .line 56
    .line 57
    new-array v2, v2, [LT/o;

    .line 58
    .line 59
    aput-object v0, v2, v1

    .line 60
    .line 61
    return-object v2

    .line 62
    :sswitch_4
    new-instance v0, LA0/e;

    .line 63
    .line 64
    invoke-direct {v0}, LA0/e;-><init>()V

    .line 65
    .line 66
    .line 67
    new-array v2, v2, [LT/o;

    .line 68
    .line 69
    aput-object v0, v2, v1

    .line 70
    .line 71
    return-object v2

    .line 72
    nop

    .line 73
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_4
        0xe -> :sswitch_3
        0xf -> :sswitch_2
        0x10 -> :sswitch_1
        0x16 -> :sswitch_0
    .end sparse-switch
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LA0/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    check-cast p1, LL/Z;

    .line 13
    .line 14
    iget-object p1, p1, LL/Z;->b:LA/i;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LA0/a;->j:I

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    const/4 v6, 0x2

    .line 8
    const/4 v7, 0x1

    .line 9
    const/4 v8, 0x0

    .line 10
    sparse-switch v1, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    new-instance v1, Lw/c;

    .line 14
    .line 15
    move-object/from16 v2, p1

    .line 16
    .line 17
    check-cast v2, Lr/q;

    .line 18
    .line 19
    invoke-direct {v1, v2}, Lw/c;-><init>(Lr/q;)V

    .line 20
    .line 21
    .line 22
    return-object v1

    .line 23
    :sswitch_0
    move-object/from16 v1, p1

    .line 24
    .line 25
    check-cast v1, Lq0/a;

    .line 26
    .line 27
    iget-wide v1, v1, Lq0/a;->b:J

    .line 28
    .line 29
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    cmp-long v3, v1, v3

    .line 35
    .line 36
    if-nez v3, :cond_0

    .line 37
    .line 38
    const-wide/16 v1, 0x0

    .line 39
    .line 40
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    return-object v1

    .line 45
    :sswitch_1
    move-object/from16 v1, p1

    .line 46
    .line 47
    check-cast v1, Lq/b;

    .line 48
    .line 49
    iget-object v2, v1, Lq/b;->d:Landroid/graphics/Bitmap;

    .line 50
    .line 51
    new-instance v9, Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 54
    .line 55
    .line 56
    iget-object v10, v1, Lq/b;->a:Ljava/lang/CharSequence;

    .line 57
    .line 58
    if-eqz v10, :cond_5

    .line 59
    .line 60
    sget-object v11, Lq/b;->r:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v9, v11, v10}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    instance-of v11, v10, Landroid/text/Spanned;

    .line 66
    .line 67
    if-eqz v11, :cond_5

    .line 68
    .line 69
    check-cast v10, Landroid/text/Spanned;

    .line 70
    .line 71
    sget-object v11, Lq/d;->a:Ljava/lang/String;

    .line 72
    .line 73
    new-instance v11, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    const-class v13, Lq/f;

    .line 83
    .line 84
    invoke-interface {v10, v8, v12, v13}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    check-cast v12, [Lq/f;

    .line 89
    .line 90
    array-length v13, v12

    .line 91
    move v14, v8

    .line 92
    :goto_0
    if-ge v14, v13, :cond_1

    .line 93
    .line 94
    aget-object v15, v12, v14

    .line 95
    .line 96
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    new-instance v3, Landroid/os/Bundle;

    .line 100
    .line 101
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 102
    .line 103
    .line 104
    sget-object v4, Lq/f;->c:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v5, v15, Lq/f;->a:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v3, v4, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sget-object v4, Lq/f;->d:Ljava/lang/String;

    .line 112
    .line 113
    iget v5, v15, Lq/f;->b:I

    .line 114
    .line 115
    invoke-virtual {v3, v4, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 116
    .line 117
    .line 118
    invoke-static {v10, v15, v7, v3}, Lq/d;->a(Landroid/text/Spanned;Ljava/lang/Object;ILandroid/os/Bundle;)Landroid/os/Bundle;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    add-int/lit8 v14, v14, 0x1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_1
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    const-class v4, Lq/g;

    .line 133
    .line 134
    invoke-interface {v10, v8, v3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    check-cast v3, [Lq/g;

    .line 139
    .line 140
    array-length v4, v3

    .line 141
    move v5, v8

    .line 142
    :goto_1
    if-ge v5, v4, :cond_2

    .line 143
    .line 144
    aget-object v7, v3, v5

    .line 145
    .line 146
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    new-instance v12, Landroid/os/Bundle;

    .line 150
    .line 151
    invoke-direct {v12}, Landroid/os/Bundle;-><init>()V

    .line 152
    .line 153
    .line 154
    sget-object v13, Lq/g;->d:Ljava/lang/String;

    .line 155
    .line 156
    iget v14, v7, Lq/g;->a:I

    .line 157
    .line 158
    invoke-virtual {v12, v13, v14}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 159
    .line 160
    .line 161
    sget-object v13, Lq/g;->e:Ljava/lang/String;

    .line 162
    .line 163
    iget v14, v7, Lq/g;->b:I

    .line 164
    .line 165
    invoke-virtual {v12, v13, v14}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 166
    .line 167
    .line 168
    sget-object v13, Lq/g;->f:Ljava/lang/String;

    .line 169
    .line 170
    iget v14, v7, Lq/g;->c:I

    .line 171
    .line 172
    invoke-virtual {v12, v13, v14}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    invoke-static {v10, v7, v6, v12}, Lq/d;->a(Landroid/text/Spanned;Ljava/lang/Object;ILandroid/os/Bundle;)Landroid/os/Bundle;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    add-int/lit8 v5, v5, 0x1

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_2
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    const-class v4, Lq/e;

    .line 190
    .line 191
    invoke-interface {v10, v8, v3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    check-cast v3, [Lq/e;

    .line 196
    .line 197
    array-length v4, v3

    .line 198
    move v5, v8

    .line 199
    :goto_2
    if-ge v5, v4, :cond_3

    .line 200
    .line 201
    aget-object v6, v3, v5

    .line 202
    .line 203
    const/4 v7, 0x3

    .line 204
    const/4 v12, 0x0

    .line 205
    invoke-static {v10, v6, v7, v12}, Lq/d;->a(Landroid/text/Spanned;Ljava/lang/Object;ILandroid/os/Bundle;)Landroid/os/Bundle;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    add-int/lit8 v5, v5, 0x1

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_3
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    const-class v4, Lq/h;

    .line 220
    .line 221
    invoke-interface {v10, v8, v3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    check-cast v3, [Lq/h;

    .line 226
    .line 227
    array-length v4, v3

    .line 228
    move v5, v8

    .line 229
    :goto_3
    if-ge v5, v4, :cond_4

    .line 230
    .line 231
    aget-object v6, v3, v5

    .line 232
    .line 233
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    new-instance v7, Landroid/os/Bundle;

    .line 237
    .line 238
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 239
    .line 240
    .line 241
    sget-object v12, Lq/h;->b:Ljava/lang/String;

    .line 242
    .line 243
    iget-object v13, v6, Lq/h;->a:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v7, v12, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    const/4 v12, 0x4

    .line 249
    invoke-static {v10, v6, v12, v7}, Lq/d;->a(Landroid/text/Spanned;Ljava/lang/Object;ILandroid/os/Bundle;)Landroid/os/Bundle;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    add-int/lit8 v5, v5, 0x1

    .line 257
    .line 258
    goto :goto_3

    .line 259
    :cond_4
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-nez v3, :cond_5

    .line 264
    .line 265
    sget-object v3, Lq/b;->s:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {v9, v3, v11}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 268
    .line 269
    .line 270
    :cond_5
    sget-object v3, Lq/b;->t:Ljava/lang/String;

    .line 271
    .line 272
    iget-object v4, v1, Lq/b;->b:Landroid/text/Layout$Alignment;

    .line 273
    .line 274
    invoke-virtual {v9, v3, v4}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 275
    .line 276
    .line 277
    sget-object v3, Lq/b;->u:Ljava/lang/String;

    .line 278
    .line 279
    iget-object v4, v1, Lq/b;->c:Landroid/text/Layout$Alignment;

    .line 280
    .line 281
    invoke-virtual {v9, v3, v4}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 282
    .line 283
    .line 284
    sget-object v3, Lq/b;->x:Ljava/lang/String;

    .line 285
    .line 286
    iget v4, v1, Lq/b;->e:F

    .line 287
    .line 288
    invoke-virtual {v9, v3, v4}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 289
    .line 290
    .line 291
    sget-object v3, Lq/b;->y:Ljava/lang/String;

    .line 292
    .line 293
    iget v4, v1, Lq/b;->f:I

    .line 294
    .line 295
    invoke-virtual {v9, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 296
    .line 297
    .line 298
    sget-object v3, Lq/b;->z:Ljava/lang/String;

    .line 299
    .line 300
    iget v4, v1, Lq/b;->g:I

    .line 301
    .line 302
    invoke-virtual {v9, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 303
    .line 304
    .line 305
    sget-object v3, Lq/b;->A:Ljava/lang/String;

    .line 306
    .line 307
    iget v4, v1, Lq/b;->h:F

    .line 308
    .line 309
    invoke-virtual {v9, v3, v4}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 310
    .line 311
    .line 312
    sget-object v3, Lq/b;->B:Ljava/lang/String;

    .line 313
    .line 314
    iget v4, v1, Lq/b;->i:I

    .line 315
    .line 316
    invoke-virtual {v9, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 317
    .line 318
    .line 319
    sget-object v3, Lq/b;->C:Ljava/lang/String;

    .line 320
    .line 321
    iget v4, v1, Lq/b;->n:I

    .line 322
    .line 323
    invoke-virtual {v9, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 324
    .line 325
    .line 326
    sget-object v3, Lq/b;->D:Ljava/lang/String;

    .line 327
    .line 328
    iget v4, v1, Lq/b;->o:F

    .line 329
    .line 330
    invoke-virtual {v9, v3, v4}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 331
    .line 332
    .line 333
    sget-object v3, Lq/b;->E:Ljava/lang/String;

    .line 334
    .line 335
    iget v4, v1, Lq/b;->j:F

    .line 336
    .line 337
    invoke-virtual {v9, v3, v4}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 338
    .line 339
    .line 340
    sget-object v3, Lq/b;->F:Ljava/lang/String;

    .line 341
    .line 342
    iget v4, v1, Lq/b;->k:F

    .line 343
    .line 344
    invoke-virtual {v9, v3, v4}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 345
    .line 346
    .line 347
    sget-object v3, Lq/b;->H:Ljava/lang/String;

    .line 348
    .line 349
    iget-boolean v4, v1, Lq/b;->l:Z

    .line 350
    .line 351
    invoke-virtual {v9, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 352
    .line 353
    .line 354
    sget-object v3, Lq/b;->G:Ljava/lang/String;

    .line 355
    .line 356
    iget v4, v1, Lq/b;->m:I

    .line 357
    .line 358
    invoke-virtual {v9, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 359
    .line 360
    .line 361
    sget-object v3, Lq/b;->I:Ljava/lang/String;

    .line 362
    .line 363
    iget v4, v1, Lq/b;->p:I

    .line 364
    .line 365
    invoke-virtual {v9, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 366
    .line 367
    .line 368
    sget-object v3, Lq/b;->J:Ljava/lang/String;

    .line 369
    .line 370
    iget v1, v1, Lq/b;->q:F

    .line 371
    .line 372
    invoke-virtual {v9, v3, v1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 373
    .line 374
    .line 375
    if-eqz v2, :cond_6

    .line 376
    .line 377
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 378
    .line 379
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 380
    .line 381
    .line 382
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 383
    .line 384
    invoke-virtual {v2, v3, v8, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    invoke-static {v2}, Lr/k;->g(Z)V

    .line 389
    .line 390
    .line 391
    sget-object v2, Lq/b;->w:Ljava/lang/String;

    .line 392
    .line 393
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    invoke-virtual {v9, v2, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 398
    .line 399
    .line 400
    :cond_6
    return-object v9

    .line 401
    :sswitch_2
    const/4 v12, 0x0

    .line 402
    move-object/from16 v1, p1

    .line 403
    .line 404
    check-cast v1, Landroid/os/Bundle;

    .line 405
    .line 406
    sget-object v2, Lq/b;->r:Ljava/lang/String;

    .line 407
    .line 408
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    if-eqz v2, :cond_c

    .line 413
    .line 414
    sget-object v3, Lq/b;->s:Ljava/lang/String;

    .line 415
    .line 416
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 417
    .line 418
    .line 419
    move-result-object v3

    .line 420
    if-eqz v3, :cond_b

    .line 421
    .line 422
    invoke-static {v2}, Landroid/text/SpannableString;->valueOf(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 423
    .line 424
    .line 425
    move-result-object v2

    .line 426
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 427
    .line 428
    .line 429
    move-result v4

    .line 430
    move v5, v8

    .line 431
    :goto_4
    if-ge v5, v4, :cond_b

    .line 432
    .line 433
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v9

    .line 437
    add-int/lit8 v5, v5, 0x1

    .line 438
    .line 439
    check-cast v9, Landroid/os/Bundle;

    .line 440
    .line 441
    sget-object v10, Lq/d;->a:Ljava/lang/String;

    .line 442
    .line 443
    invoke-virtual {v9, v10}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 444
    .line 445
    .line 446
    move-result v10

    .line 447
    sget-object v11, Lq/d;->b:Ljava/lang/String;

    .line 448
    .line 449
    invoke-virtual {v9, v11}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 450
    .line 451
    .line 452
    move-result v11

    .line 453
    sget-object v13, Lq/d;->c:Ljava/lang/String;

    .line 454
    .line 455
    invoke-virtual {v9, v13}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 456
    .line 457
    .line 458
    move-result v13

    .line 459
    sget-object v14, Lq/d;->d:Ljava/lang/String;

    .line 460
    .line 461
    const/4 v15, -0x1

    .line 462
    invoke-virtual {v9, v14, v15}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 463
    .line 464
    .line 465
    move-result v14

    .line 466
    sget-object v15, Lq/d;->e:Ljava/lang/String;

    .line 467
    .line 468
    invoke-virtual {v9, v15}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 469
    .line 470
    .line 471
    move-result-object v9

    .line 472
    if-eq v14, v7, :cond_a

    .line 473
    .line 474
    if-eq v14, v6, :cond_9

    .line 475
    .line 476
    const/4 v15, 0x3

    .line 477
    if-eq v14, v15, :cond_8

    .line 478
    .line 479
    const/4 v6, 0x4

    .line 480
    if-eq v14, v6, :cond_7

    .line 481
    .line 482
    goto :goto_5

    .line 483
    :cond_7
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 484
    .line 485
    .line 486
    new-instance v14, Lq/h;

    .line 487
    .line 488
    sget-object v6, Lq/h;->b:Ljava/lang/String;

    .line 489
    .line 490
    invoke-virtual {v9, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v6

    .line 494
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 495
    .line 496
    .line 497
    invoke-direct {v14, v6}, Lq/h;-><init>(Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    invoke-interface {v2, v14, v10, v11, v13}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 501
    .line 502
    .line 503
    goto :goto_5

    .line 504
    :cond_8
    new-instance v6, Lq/e;

    .line 505
    .line 506
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 507
    .line 508
    .line 509
    invoke-interface {v2, v6, v10, v11, v13}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 510
    .line 511
    .line 512
    goto :goto_5

    .line 513
    :cond_9
    const/4 v15, 0x3

    .line 514
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 515
    .line 516
    .line 517
    new-instance v6, Lq/g;

    .line 518
    .line 519
    sget-object v14, Lq/g;->d:Ljava/lang/String;

    .line 520
    .line 521
    invoke-virtual {v9, v14}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 522
    .line 523
    .line 524
    move-result v14

    .line 525
    sget-object v7, Lq/g;->e:Ljava/lang/String;

    .line 526
    .line 527
    invoke-virtual {v9, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 528
    .line 529
    .line 530
    move-result v7

    .line 531
    sget-object v12, Lq/g;->f:Ljava/lang/String;

    .line 532
    .line 533
    invoke-virtual {v9, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 534
    .line 535
    .line 536
    move-result v9

    .line 537
    invoke-direct {v6, v14, v7, v9}, Lq/g;-><init>(III)V

    .line 538
    .line 539
    .line 540
    invoke-interface {v2, v6, v10, v11, v13}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 541
    .line 542
    .line 543
    goto :goto_5

    .line 544
    :cond_a
    const/4 v15, 0x3

    .line 545
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 546
    .line 547
    .line 548
    new-instance v6, Lq/f;

    .line 549
    .line 550
    sget-object v7, Lq/f;->c:Ljava/lang/String;

    .line 551
    .line 552
    invoke-virtual {v9, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v7

    .line 556
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 557
    .line 558
    .line 559
    sget-object v12, Lq/f;->d:Ljava/lang/String;

    .line 560
    .line 561
    invoke-virtual {v9, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 562
    .line 563
    .line 564
    move-result v9

    .line 565
    invoke-direct {v6, v7, v9}, Lq/f;-><init>(Ljava/lang/String;I)V

    .line 566
    .line 567
    .line 568
    invoke-interface {v2, v6, v10, v11, v13}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 569
    .line 570
    .line 571
    :goto_5
    const/4 v6, 0x2

    .line 572
    const/4 v7, 0x1

    .line 573
    const/4 v12, 0x0

    .line 574
    goto/16 :goto_4

    .line 575
    .line 576
    :cond_b
    move-object/from16 v17, v2

    .line 577
    .line 578
    goto :goto_6

    .line 579
    :cond_c
    const/16 v17, 0x0

    .line 580
    .line 581
    :goto_6
    sget-object v2, Lq/b;->t:Ljava/lang/String;

    .line 582
    .line 583
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 584
    .line 585
    .line 586
    move-result-object v2

    .line 587
    check-cast v2, Landroid/text/Layout$Alignment;

    .line 588
    .line 589
    if-eqz v2, :cond_d

    .line 590
    .line 591
    move-object/from16 v18, v2

    .line 592
    .line 593
    goto :goto_7

    .line 594
    :cond_d
    const/16 v18, 0x0

    .line 595
    .line 596
    :goto_7
    sget-object v2, Lq/b;->u:Ljava/lang/String;

    .line 597
    .line 598
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    check-cast v2, Landroid/text/Layout$Alignment;

    .line 603
    .line 604
    if-eqz v2, :cond_e

    .line 605
    .line 606
    move-object/from16 v19, v2

    .line 607
    .line 608
    goto :goto_8

    .line 609
    :cond_e
    const/16 v19, 0x0

    .line 610
    .line 611
    :goto_8
    sget-object v2, Lq/b;->v:Ljava/lang/String;

    .line 612
    .line 613
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    check-cast v2, Landroid/graphics/Bitmap;

    .line 618
    .line 619
    if-eqz v2, :cond_f

    .line 620
    .line 621
    move-object/from16 v20, v2

    .line 622
    .line 623
    goto :goto_9

    .line 624
    :cond_f
    sget-object v2, Lq/b;->w:Ljava/lang/String;

    .line 625
    .line 626
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 627
    .line 628
    .line 629
    move-result-object v2

    .line 630
    if-eqz v2, :cond_10

    .line 631
    .line 632
    array-length v3, v2

    .line 633
    invoke-static {v2, v8, v3}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 634
    .line 635
    .line 636
    move-result-object v4

    .line 637
    move-object/from16 v20, v4

    .line 638
    .line 639
    goto :goto_9

    .line 640
    :cond_10
    const/16 v20, 0x0

    .line 641
    .line 642
    :goto_9
    sget-object v2, Lq/b;->x:Ljava/lang/String;

    .line 643
    .line 644
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 645
    .line 646
    .line 647
    move-result v3

    .line 648
    const v4, -0x800001

    .line 649
    .line 650
    .line 651
    const/high16 v5, -0x80000000

    .line 652
    .line 653
    if-eqz v3, :cond_11

    .line 654
    .line 655
    sget-object v3, Lq/b;->y:Ljava/lang/String;

    .line 656
    .line 657
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 658
    .line 659
    .line 660
    move-result v6

    .line 661
    if-eqz v6, :cond_11

    .line 662
    .line 663
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 664
    .line 665
    .line 666
    move-result v2

    .line 667
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 668
    .line 669
    .line 670
    move-result v3

    .line 671
    move/from16 v21, v2

    .line 672
    .line 673
    move/from16 v22, v3

    .line 674
    .line 675
    goto :goto_a

    .line 676
    :cond_11
    move/from16 v21, v4

    .line 677
    .line 678
    move/from16 v22, v5

    .line 679
    .line 680
    :goto_a
    sget-object v2, Lq/b;->z:Ljava/lang/String;

    .line 681
    .line 682
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 683
    .line 684
    .line 685
    move-result v3

    .line 686
    if-eqz v3, :cond_12

    .line 687
    .line 688
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 689
    .line 690
    .line 691
    move-result v2

    .line 692
    move/from16 v23, v2

    .line 693
    .line 694
    goto :goto_b

    .line 695
    :cond_12
    move/from16 v23, v5

    .line 696
    .line 697
    :goto_b
    sget-object v2, Lq/b;->A:Ljava/lang/String;

    .line 698
    .line 699
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 700
    .line 701
    .line 702
    move-result v3

    .line 703
    if-eqz v3, :cond_13

    .line 704
    .line 705
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 706
    .line 707
    .line 708
    move-result v2

    .line 709
    move/from16 v24, v2

    .line 710
    .line 711
    goto :goto_c

    .line 712
    :cond_13
    move/from16 v24, v4

    .line 713
    .line 714
    :goto_c
    sget-object v2, Lq/b;->B:Ljava/lang/String;

    .line 715
    .line 716
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 717
    .line 718
    .line 719
    move-result v3

    .line 720
    if-eqz v3, :cond_14

    .line 721
    .line 722
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 723
    .line 724
    .line 725
    move-result v2

    .line 726
    move/from16 v25, v2

    .line 727
    .line 728
    goto :goto_d

    .line 729
    :cond_14
    move/from16 v25, v5

    .line 730
    .line 731
    :goto_d
    sget-object v2, Lq/b;->D:Ljava/lang/String;

    .line 732
    .line 733
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 734
    .line 735
    .line 736
    move-result v3

    .line 737
    if-eqz v3, :cond_15

    .line 738
    .line 739
    sget-object v3, Lq/b;->C:Ljava/lang/String;

    .line 740
    .line 741
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 742
    .line 743
    .line 744
    move-result v6

    .line 745
    if-eqz v6, :cond_15

    .line 746
    .line 747
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 748
    .line 749
    .line 750
    move-result v2

    .line 751
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 752
    .line 753
    .line 754
    move-result v3

    .line 755
    move/from16 v27, v2

    .line 756
    .line 757
    move/from16 v26, v3

    .line 758
    .line 759
    goto :goto_e

    .line 760
    :cond_15
    move/from16 v27, v4

    .line 761
    .line 762
    move/from16 v26, v5

    .line 763
    .line 764
    :goto_e
    sget-object v2, Lq/b;->E:Ljava/lang/String;

    .line 765
    .line 766
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 767
    .line 768
    .line 769
    move-result v3

    .line 770
    if-eqz v3, :cond_16

    .line 771
    .line 772
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 773
    .line 774
    .line 775
    move-result v2

    .line 776
    move/from16 v28, v2

    .line 777
    .line 778
    goto :goto_f

    .line 779
    :cond_16
    move/from16 v28, v4

    .line 780
    .line 781
    :goto_f
    sget-object v2, Lq/b;->F:Ljava/lang/String;

    .line 782
    .line 783
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 784
    .line 785
    .line 786
    move-result v3

    .line 787
    if-eqz v3, :cond_17

    .line 788
    .line 789
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 790
    .line 791
    .line 792
    move-result v4

    .line 793
    :cond_17
    move/from16 v29, v4

    .line 794
    .line 795
    sget-object v2, Lq/b;->G:Ljava/lang/String;

    .line 796
    .line 797
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 798
    .line 799
    .line 800
    move-result v3

    .line 801
    if-eqz v3, :cond_18

    .line 802
    .line 803
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 804
    .line 805
    .line 806
    move-result v2

    .line 807
    const/4 v7, 0x1

    .line 808
    :goto_10
    move/from16 v31, v2

    .line 809
    .line 810
    goto :goto_11

    .line 811
    :cond_18
    const/high16 v2, -0x1000000

    .line 812
    .line 813
    move v7, v8

    .line 814
    goto :goto_10

    .line 815
    :goto_11
    sget-object v2, Lq/b;->H:Ljava/lang/String;

    .line 816
    .line 817
    invoke-virtual {v1, v2, v8}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 818
    .line 819
    .line 820
    move-result v2

    .line 821
    if-nez v2, :cond_19

    .line 822
    .line 823
    move/from16 v30, v8

    .line 824
    .line 825
    goto :goto_12

    .line 826
    :cond_19
    move/from16 v30, v7

    .line 827
    .line 828
    :goto_12
    sget-object v2, Lq/b;->I:Ljava/lang/String;

    .line 829
    .line 830
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 831
    .line 832
    .line 833
    move-result v3

    .line 834
    if-eqz v3, :cond_1a

    .line 835
    .line 836
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 837
    .line 838
    .line 839
    move-result v5

    .line 840
    :cond_1a
    move/from16 v32, v5

    .line 841
    .line 842
    sget-object v2, Lq/b;->J:Ljava/lang/String;

    .line 843
    .line 844
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 845
    .line 846
    .line 847
    move-result v3

    .line 848
    if-eqz v3, :cond_1b

    .line 849
    .line 850
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 851
    .line 852
    .line 853
    move-result v1

    .line 854
    :goto_13
    move/from16 v33, v1

    .line 855
    .line 856
    goto :goto_14

    .line 857
    :cond_1b
    const/4 v1, 0x0

    .line 858
    goto :goto_13

    .line 859
    :goto_14
    new-instance v16, Lq/b;

    .line 860
    .line 861
    invoke-direct/range {v16 .. v33}, Lq/b;-><init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;Landroid/text/Layout$Alignment;Landroid/graphics/Bitmap;FIIFIIFFFZIIF)V

    .line 862
    .line 863
    .line 864
    return-object v16

    .line 865
    :sswitch_3
    move-object/from16 v1, p1

    .line 866
    .line 867
    check-cast v1, Lo/o;

    .line 868
    .line 869
    new-instance v2, Ljava/lang/StringBuilder;

    .line 870
    .line 871
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 872
    .line 873
    .line 874
    iget-object v3, v1, Lo/o;->a:Ljava/lang/String;

    .line 875
    .line 876
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 877
    .line 878
    .line 879
    const-string v3, ": "

    .line 880
    .line 881
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 882
    .line 883
    .line 884
    iget-object v1, v1, Lo/o;->b:Ljava/lang/String;

    .line 885
    .line 886
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 887
    .line 888
    .line 889
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v1

    .line 893
    return-object v1

    .line 894
    :sswitch_4
    move-object/from16 v1, p1

    .line 895
    .line 896
    check-cast v1, Ln0/r;

    .line 897
    .line 898
    return-object v1

    .line 899
    :sswitch_5
    move-object/from16 v1, p1

    .line 900
    .line 901
    check-cast v1, Lq0/a;

    .line 902
    .line 903
    iget-wide v1, v1, Lq0/a;->c:J

    .line 904
    .line 905
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 906
    .line 907
    .line 908
    move-result-object v1

    .line 909
    return-object v1

    .line 910
    :sswitch_6
    move-object/from16 v1, p1

    .line 911
    .line 912
    check-cast v1, Lq0/a;

    .line 913
    .line 914
    iget-wide v1, v1, Lq0/a;->b:J

    .line 915
    .line 916
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 917
    .line 918
    .line 919
    move-result-object v1

    .line 920
    return-object v1

    .line 921
    :sswitch_7
    move-object/from16 v1, p1

    .line 922
    .line 923
    check-cast v1, Lo/P;

    .line 924
    .line 925
    iget v1, v1, Lo/P;->c:I

    .line 926
    .line 927
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 928
    .line 929
    .line 930
    move-result-object v1

    .line 931
    return-object v1

    .line 932
    :sswitch_8
    move-object/from16 v1, p1

    .line 933
    .line 934
    check-cast v1, LL/A;

    .line 935
    .line 936
    invoke-interface {v1}, LL/A;->n()LL/k0;

    .line 937
    .line 938
    .line 939
    move-result-object v1

    .line 940
    iget-object v1, v1, LL/k0;->b:LS0/Z;

    .line 941
    .line 942
    new-instance v3, LA0/a;

    .line 943
    .line 944
    invoke-direct {v3, v2}, LA0/a;-><init>(I)V

    .line 945
    .line 946
    .line 947
    invoke-static {v1, v3}, LS0/r;->u(Ljava/util/List;LR0/d;)Ljava/util/AbstractList;

    .line 948
    .line 949
    .line 950
    move-result-object v1

    .line 951
    invoke-static {v1}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 952
    .line 953
    .line 954
    move-result-object v1

    .line 955
    return-object v1

    .line 956
    :sswitch_9
    move-object/from16 v1, p1

    .line 957
    .line 958
    check-cast v1, LT/o;

    .line 959
    .line 960
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 961
    .line 962
    .line 963
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 964
    .line 965
    .line 966
    move-result-object v1

    .line 967
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v1

    .line 971
    return-object v1

    .line 972
    :sswitch_a
    move-object/from16 v1, p1

    .line 973
    .line 974
    check-cast v1, LM/j;

    .line 975
    .line 976
    iget v1, v1, LM/j;->j:I

    .line 977
    .line 978
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 979
    .line 980
    .line 981
    move-result-object v1

    .line 982
    invoke-static {v1}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 983
    .line 984
    .line 985
    move-result-object v1

    .line 986
    return-object v1

    .line 987
    :sswitch_b
    move-object/from16 v1, p1

    .line 988
    .line 989
    check-cast v1, LB/u;

    .line 990
    .line 991
    invoke-virtual {v1}, LB/u;->a()V

    .line 992
    .line 993
    .line 994
    iget-object v1, v1, LB/u;->R:LL/k0;

    .line 995
    .line 996
    iget-object v1, v1, LL/k0;->b:LS0/Z;

    .line 997
    .line 998
    new-instance v3, LA0/a;

    .line 999
    .line 1000
    invoke-direct {v3, v2}, LA0/a;-><init>(I)V

    .line 1001
    .line 1002
    .line 1003
    invoke-static {v1, v3}, LS0/r;->u(Ljava/util/List;LR0/d;)Ljava/util/AbstractList;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v1

    .line 1007
    invoke-static {v1}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v1

    .line 1011
    return-object v1

    .line 1012
    nop

    .line 1013
    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_b
        0x4 -> :sswitch_a
        0x5 -> :sswitch_9
        0x6 -> :sswitch_8
        0x8 -> :sswitch_7
        0x9 -> :sswitch_6
        0xa -> :sswitch_5
        0x15 -> :sswitch_4
        0x17 -> :sswitch_3
        0x19 -> :sswitch_2
        0x1a -> :sswitch_1
        0x1b -> :sswitch_0
    .end sparse-switch
.end method

.method public c(Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->hasFocus()Z

    move-result p1

    return p1
.end method

.method public e()Ljava/lang/reflect/Constructor;
    .locals 5

    .line 1
    iget v0, p0, LA0/a;->j:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-class v2, LT/o;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    const-string v0, "androidx.media3.decoder.midi.MidiExtractor"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :pswitch_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    .line 26
    const-string v3, "androidx.media3.decoder.flac.FlacLibrary"

    .line 27
    .line 28
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "isAvailable"

    .line 33
    .line 34
    invoke-virtual {v3, v4, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3, v1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v0, v3}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    const-string v0, "androidx.media3.decoder.flac.FlacExtractor"

    .line 49
    .line 50
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 59
    .line 60
    filled-new-array {v1}, [Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    :cond_0
    return-object v1

    .line 69
    :pswitch_data_0
    .packed-switch 0xc
        :pswitch_0
    .end packed-switch
.end method
