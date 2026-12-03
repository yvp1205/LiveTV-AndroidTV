.class public final LE/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE/A;
.implements LL/c0;


# instance fields
.field public j:I

.field public k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-array p1, p1, [J

    iput-object p1, p0, LE/B;->k:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LE/B;->j:I

    iput-object p2, p0, LE/B;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    packed-switch p1, :pswitch_data_0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Lr/o;

    const/16 p2, 0x8

    invoke-direct {p1, p2}, Lr/o;-><init>(I)V

    iput-object p1, p0, LE/B;->k:Ljava/lang/Object;

    return-void

    :pswitch_0
    const/16 p1, 0x20

    .line 7
    invoke-direct {p0, p1}, LE/B;-><init>(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput-object p1, p0, LE/B;->k:Ljava/lang/Object;

    iput p2, p0, LE/B;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH/v;

    .line 4
    .line 5
    iget-object v0, v0, LH/v;->u:LB/y;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    throw v0
.end method

.method public b(J)V
    .locals 3

    .line 1
    iget v0, p0, LE/B;->j:I

    .line 2
    .line 3
    iget-object v1, p0, LE/B;->k:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, [J

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    if-ne v0, v2, :cond_0

    .line 9
    .line 10
    mul-int/lit8 v0, v0, 0x2

    .line 11
    .line 12
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, [J

    .line 21
    .line 22
    iget v1, p0, LE/B;->j:I

    .line 23
    .line 24
    add-int/lit8 v2, v1, 0x1

    .line 25
    .line 26
    iput v2, p0, LE/B;->j:I

    .line 27
    .line 28
    aput-wide p1, v0, v1

    .line 29
    .line 30
    return-void
.end method

.method public c([J)V
    .locals 5

    .line 1
    iget v0, p0, LE/B;->j:I

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget-object v1, p0, LE/B;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, [J

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    if-le v0, v2, :cond_0

    .line 11
    .line 12
    array-length v2, v1

    .line 13
    mul-int/lit8 v2, v2, 0x2

    .line 14
    .line 15
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, LE/B;->k:Ljava/lang/Object;

    .line 24
    .line 25
    :cond_0
    iget-object v1, p0, LE/B;->k:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, [J

    .line 28
    .line 29
    iget v2, p0, LE/B;->j:I

    .line 30
    .line 31
    array-length v3, p1

    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-static {p1, v4, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 34
    .line 35
    .line 36
    iput v0, p0, LE/B;->j:I

    .line 37
    .line 38
    return-void
.end method

.method public d(ILr/n;)Lz0/F;
    .locals 4

    .line 1
    iget-object v0, p2, Lr/n;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq p1, v1, :cond_e

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq p1, v2, :cond_d

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    if-eq p1, v2, :cond_d

    .line 13
    .line 14
    const/16 v3, 0x15

    .line 15
    .line 16
    if-eq p1, v3, :cond_c

    .line 17
    .line 18
    const/16 v3, 0x1b

    .line 19
    .line 20
    if-eq p1, v3, :cond_a

    .line 21
    .line 22
    const/16 v2, 0x24

    .line 23
    .line 24
    if-eq p1, v2, :cond_9

    .line 25
    .line 26
    const/16 v2, 0x2d

    .line 27
    .line 28
    if-eq p1, v2, :cond_8

    .line 29
    .line 30
    const/16 v2, 0x59

    .line 31
    .line 32
    if-eq p1, v2, :cond_7

    .line 33
    .line 34
    const/16 v2, 0xac

    .line 35
    .line 36
    if-eq p1, v2, :cond_6

    .line 37
    .line 38
    const/16 v2, 0x101

    .line 39
    .line 40
    if-eq p1, v2, :cond_5

    .line 41
    .line 42
    const/16 v2, 0x8a

    .line 43
    .line 44
    if-eq p1, v2, :cond_4

    .line 45
    .line 46
    const/16 v2, 0x8b

    .line 47
    .line 48
    if-eq p1, v2, :cond_3

    .line 49
    .line 50
    packed-switch p1, :pswitch_data_0

    .line 51
    .line 52
    .line 53
    packed-switch p1, :pswitch_data_1

    .line 54
    .line 55
    .line 56
    packed-switch p1, :pswitch_data_2

    .line 57
    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :pswitch_0
    const/16 p1, 0x10

    .line 62
    .line 63
    invoke-virtual {p0, p1}, LE/B;->h(I)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_0

    .line 68
    .line 69
    goto/16 :goto_0

    .line 70
    .line 71
    :cond_0
    new-instance p1, Lz0/B;

    .line 72
    .line 73
    new-instance p2, LC/p;

    .line 74
    .line 75
    const-string v0, "application/x-scte35"

    .line 76
    .line 77
    invoke-direct {p2, v0}, LC/p;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p1, p2}, Lz0/B;-><init>(Lz0/A;)V

    .line 81
    .line 82
    .line 83
    return-object p1

    .line 84
    :pswitch_1
    const/16 p1, 0x40

    .line 85
    .line 86
    invoke-virtual {p0, p1}, LE/B;->h(I)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_4

    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :pswitch_2
    new-instance p1, Lz0/w;

    .line 95
    .line 96
    new-instance v1, Lz0/b;

    .line 97
    .line 98
    invoke-virtual {p2}, Lr/n;->e()I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    const/4 v2, 0x0

    .line 103
    invoke-direct {v1, p2, v2, v0}, Lz0/b;-><init>(IILjava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-direct {p1, v1}, Lz0/w;-><init>(Lz0/h;)V

    .line 107
    .line 108
    .line 109
    return-object p1

    .line 110
    :pswitch_3
    invoke-virtual {p0, v1}, LE/B;->h(I)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_1

    .line 115
    .line 116
    goto/16 :goto_0

    .line 117
    .line 118
    :cond_1
    new-instance p1, Lz0/w;

    .line 119
    .line 120
    new-instance v1, Lz0/s;

    .line 121
    .line 122
    invoke-virtual {p2}, Lr/n;->e()I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    invoke-direct {v1, v0, p2}, Lz0/s;-><init>(Ljava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    invoke-direct {p1, v1}, Lz0/w;-><init>(Lz0/h;)V

    .line 130
    .line 131
    .line 132
    return-object p1

    .line 133
    :pswitch_4
    new-instance p1, Lz0/w;

    .line 134
    .line 135
    new-instance v0, Lz0/m;

    .line 136
    .line 137
    new-instance v1, Ll1/n;

    .line 138
    .line 139
    invoke-virtual {p0, p2}, LE/B;->g(Lr/n;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-direct {v1, p2}, Ll1/n;-><init>(Ljava/util/List;)V

    .line 144
    .line 145
    .line 146
    invoke-direct {v0, v1}, Lz0/m;-><init>(Ll1/n;)V

    .line 147
    .line 148
    .line 149
    invoke-direct {p1, v0}, Lz0/w;-><init>(Lz0/h;)V

    .line 150
    .line 151
    .line 152
    return-object p1

    .line 153
    :pswitch_5
    invoke-virtual {p0, v1}, LE/B;->h(I)Z

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    if-eqz p1, :cond_2

    .line 158
    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_2
    new-instance p1, Lz0/w;

    .line 162
    .line 163
    new-instance v1, Lz0/e;

    .line 164
    .line 165
    const/4 v2, 0x0

    .line 166
    invoke-virtual {p2}, Lr/n;->e()I

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    invoke-direct {v1, p2, v0, v2}, Lz0/e;-><init>(ILjava/lang/String;Z)V

    .line 171
    .line 172
    .line 173
    invoke-direct {p1, v1}, Lz0/w;-><init>(Lz0/h;)V

    .line 174
    .line 175
    .line 176
    return-object p1

    .line 177
    :cond_3
    new-instance p1, Lz0/w;

    .line 178
    .line 179
    new-instance v1, Lz0/f;

    .line 180
    .line 181
    invoke-virtual {p2}, Lr/n;->e()I

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    const/16 v2, 0x1520

    .line 186
    .line 187
    invoke-direct {v1, p2, v2, v0}, Lz0/f;-><init>(IILjava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-direct {p1, v1}, Lz0/w;-><init>(Lz0/h;)V

    .line 191
    .line 192
    .line 193
    return-object p1

    .line 194
    :cond_4
    :pswitch_6
    new-instance p1, Lz0/w;

    .line 195
    .line 196
    new-instance v1, Lz0/f;

    .line 197
    .line 198
    invoke-virtual {p2}, Lr/n;->e()I

    .line 199
    .line 200
    .line 201
    move-result p2

    .line 202
    const/16 v2, 0x1000

    .line 203
    .line 204
    invoke-direct {v1, p2, v2, v0}, Lz0/f;-><init>(IILjava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-direct {p1, v1}, Lz0/w;-><init>(Lz0/h;)V

    .line 208
    .line 209
    .line 210
    return-object p1

    .line 211
    :cond_5
    new-instance p1, Lz0/B;

    .line 212
    .line 213
    new-instance p2, LC/p;

    .line 214
    .line 215
    const-string v0, "application/vnd.dvb.ait"

    .line 216
    .line 217
    invoke-direct {p2, v0}, LC/p;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-direct {p1, p2}, Lz0/B;-><init>(Lz0/A;)V

    .line 221
    .line 222
    .line 223
    return-object p1

    .line 224
    :cond_6
    new-instance p1, Lz0/w;

    .line 225
    .line 226
    new-instance v1, Lz0/b;

    .line 227
    .line 228
    invoke-virtual {p2}, Lr/n;->e()I

    .line 229
    .line 230
    .line 231
    move-result p2

    .line 232
    const/4 v2, 0x1

    .line 233
    invoke-direct {v1, p2, v2, v0}, Lz0/b;-><init>(IILjava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-direct {p1, v1}, Lz0/w;-><init>(Lz0/h;)V

    .line 237
    .line 238
    .line 239
    return-object p1

    .line 240
    :cond_7
    new-instance p1, Lz0/w;

    .line 241
    .line 242
    new-instance v0, Lz0/g;

    .line 243
    .line 244
    iget-object p2, p2, Lr/n;->c:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast p2, Ljava/util/List;

    .line 247
    .line 248
    invoke-direct {v0, p2}, Lz0/g;-><init>(Ljava/util/List;)V

    .line 249
    .line 250
    .line 251
    invoke-direct {p1, v0}, Lz0/w;-><init>(Lz0/h;)V

    .line 252
    .line 253
    .line 254
    return-object p1

    .line 255
    :cond_8
    new-instance p1, Lz0/w;

    .line 256
    .line 257
    new-instance p2, Lz0/u;

    .line 258
    .line 259
    invoke-direct {p2}, Lz0/u;-><init>()V

    .line 260
    .line 261
    .line 262
    invoke-direct {p1, p2}, Lz0/w;-><init>(Lz0/h;)V

    .line 263
    .line 264
    .line 265
    return-object p1

    .line 266
    :cond_9
    new-instance p1, Lz0/w;

    .line 267
    .line 268
    new-instance v0, Lz0/r;

    .line 269
    .line 270
    new-instance v1, LC/p;

    .line 271
    .line 272
    invoke-virtual {p0, p2}, LE/B;->g(Lr/n;)Ljava/util/List;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    invoke-direct {v1, p2}, LC/p;-><init>(Ljava/util/List;)V

    .line 277
    .line 278
    .line 279
    invoke-direct {v0, v1}, Lz0/r;-><init>(LC/p;)V

    .line 280
    .line 281
    .line 282
    invoke-direct {p1, v0}, Lz0/w;-><init>(Lz0/h;)V

    .line 283
    .line 284
    .line 285
    return-object p1

    .line 286
    :cond_a
    invoke-virtual {p0, v2}, LE/B;->h(I)Z

    .line 287
    .line 288
    .line 289
    move-result p1

    .line 290
    if-eqz p1, :cond_b

    .line 291
    .line 292
    :goto_0
    const/4 p1, 0x0

    .line 293
    return-object p1

    .line 294
    :cond_b
    new-instance p1, Lz0/w;

    .line 295
    .line 296
    new-instance v0, Lz0/p;

    .line 297
    .line 298
    new-instance v1, LC/p;

    .line 299
    .line 300
    invoke-virtual {p0, p2}, LE/B;->g(Lr/n;)Ljava/util/List;

    .line 301
    .line 302
    .line 303
    move-result-object p2

    .line 304
    invoke-direct {v1, p2}, LC/p;-><init>(Ljava/util/List;)V

    .line 305
    .line 306
    .line 307
    const/4 p2, 0x1

    .line 308
    invoke-virtual {p0, p2}, LE/B;->h(I)Z

    .line 309
    .line 310
    .line 311
    move-result p2

    .line 312
    const/16 v2, 0x8

    .line 313
    .line 314
    invoke-virtual {p0, v2}, LE/B;->h(I)Z

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    invoke-direct {v0, v1, p2, v2}, Lz0/p;-><init>(LC/p;ZZ)V

    .line 319
    .line 320
    .line 321
    invoke-direct {p1, v0}, Lz0/w;-><init>(Lz0/h;)V

    .line 322
    .line 323
    .line 324
    return-object p1

    .line 325
    :cond_c
    new-instance p1, Lz0/w;

    .line 326
    .line 327
    new-instance p2, Lz0/g;

    .line 328
    .line 329
    invoke-direct {p2}, Lz0/g;-><init>()V

    .line 330
    .line 331
    .line 332
    invoke-direct {p1, p2}, Lz0/w;-><init>(Lz0/h;)V

    .line 333
    .line 334
    .line 335
    return-object p1

    .line 336
    :cond_d
    new-instance p1, Lz0/w;

    .line 337
    .line 338
    new-instance v1, Lz0/t;

    .line 339
    .line 340
    invoke-virtual {p2}, Lr/n;->e()I

    .line 341
    .line 342
    .line 343
    move-result p2

    .line 344
    invoke-direct {v1, v0, p2}, Lz0/t;-><init>(Ljava/lang/String;I)V

    .line 345
    .line 346
    .line 347
    invoke-direct {p1, v1}, Lz0/w;-><init>(Lz0/h;)V

    .line 348
    .line 349
    .line 350
    return-object p1

    .line 351
    :cond_e
    :pswitch_7
    new-instance p1, Lz0/w;

    .line 352
    .line 353
    new-instance v0, Lz0/j;

    .line 354
    .line 355
    new-instance v1, Ll1/n;

    .line 356
    .line 357
    invoke-virtual {p0, p2}, LE/B;->g(Lr/n;)Ljava/util/List;

    .line 358
    .line 359
    .line 360
    move-result-object p2

    .line 361
    invoke-direct {v1, p2}, Ll1/n;-><init>(Ljava/util/List;)V

    .line 362
    .line 363
    .line 364
    invoke-direct {v0, v1}, Lz0/j;-><init>(Ll1/n;)V

    .line 365
    .line 366
    .line 367
    invoke-direct {p1, v0}, Lz0/w;-><init>(Lz0/h;)V

    .line 368
    .line 369
    .line 370
    return-object p1

    .line 371
    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    :pswitch_data_1
    .packed-switch 0x80
        :pswitch_7
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    :pswitch_data_2
    .packed-switch 0x86
        :pswitch_0
        :pswitch_2
        :pswitch_6
    .end packed-switch
.end method

.method public e(I)Landroid/media/MediaCodecInfo;
    .locals 2

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Landroid/media/MediaCodecInfo;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/media/MediaCodecList;

    .line 8
    .line 9
    iget v1, p0, LE/B;->j:I

    .line 10
    .line 11
    invoke-direct {v0, v1}, Landroid/media/MediaCodecList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/media/MediaCodecList;->getCodecInfos()[Landroid/media/MediaCodecInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, [Landroid/media/MediaCodecInfo;

    .line 23
    .line 24
    aget-object p1, v0, p1

    .line 25
    .line 26
    return-object p1
.end method

.method public f(I)J
    .locals 3

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, LE/B;->j:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, [J

    .line 10
    .line 11
    aget-wide v1, v0, p1

    .line 12
    .line 13
    return-wide v1

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "Invalid index "

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p1, ", size is "

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget p1, p0, LE/B;->j:I

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

.method public g(Lr/n;)Ljava/util/List;
    .locals 11

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/List;

    .line 4
    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    invoke-virtual {p0, v1}, LE/B;->h(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v1, Lr/o;

    .line 15
    .line 16
    iget-object p1, p1, Lr/n;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, [B

    .line 19
    .line 20
    invoke-direct {v1, p1}, Lr/o;-><init>([B)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {v1}, Lr/o;->a()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-lez p1, :cond_8

    .line 28
    .line 29
    invoke-virtual {v1}, Lr/o;->u()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-virtual {v1}, Lr/o;->u()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    iget v3, v1, Lr/o;->b:I

    .line 38
    .line 39
    add-int/2addr v3, v2

    .line 40
    const/16 v2, 0x86

    .line 41
    .line 42
    if-ne p1, v2, :cond_7

    .line 43
    .line 44
    new-instance p1, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lr/o;->u()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    and-int/lit8 v0, v0, 0x1f

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    move v4, v2

    .line 57
    :goto_1
    if-ge v4, v0, :cond_6

    .line 58
    .line 59
    const/4 v5, 0x3

    .line 60
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 61
    .line 62
    invoke-virtual {v1, v5, v6}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v1}, Lr/o;->u()I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    and-int/lit16 v7, v6, 0x80

    .line 71
    .line 72
    const/4 v8, 0x1

    .line 73
    if-eqz v7, :cond_1

    .line 74
    .line 75
    move v7, v8

    .line 76
    goto :goto_2

    .line 77
    :cond_1
    move v7, v2

    .line 78
    :goto_2
    if-eqz v7, :cond_2

    .line 79
    .line 80
    and-int/lit8 v6, v6, 0x3f

    .line 81
    .line 82
    const-string v9, "application/cea-708"

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_2
    const-string v9, "application/cea-608"

    .line 86
    .line 87
    move v6, v8

    .line 88
    :goto_3
    invoke-virtual {v1}, Lr/o;->u()I

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    int-to-byte v10, v10

    .line 93
    invoke-virtual {v1, v8}, Lr/o;->H(I)V

    .line 94
    .line 95
    .line 96
    if-eqz v7, :cond_5

    .line 97
    .line 98
    and-int/lit8 v7, v10, 0x40

    .line 99
    .line 100
    if-eqz v7, :cond_3

    .line 101
    .line 102
    move v7, v8

    .line 103
    goto :goto_4

    .line 104
    :cond_3
    move v7, v2

    .line 105
    :goto_4
    sget-object v10, Lr/a;->a:[B

    .line 106
    .line 107
    if-eqz v7, :cond_4

    .line 108
    .line 109
    new-array v7, v8, [B

    .line 110
    .line 111
    aput-byte v8, v7, v2

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_4
    new-array v7, v8, [B

    .line 115
    .line 116
    aput-byte v2, v7, v2

    .line 117
    .line 118
    :goto_5
    invoke-static {v7}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    goto :goto_6

    .line 123
    :cond_5
    const/4 v7, 0x0

    .line 124
    :goto_6
    new-instance v8, Lo/m;

    .line 125
    .line 126
    invoke-direct {v8}, Lo/m;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-static {v9}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    iput-object v9, v8, Lo/m;->m:Ljava/lang/String;

    .line 134
    .line 135
    iput-object v5, v8, Lo/m;->d:Ljava/lang/String;

    .line 136
    .line 137
    iput v6, v8, Lo/m;->G:I

    .line 138
    .line 139
    iput-object v7, v8, Lo/m;->p:Ljava/util/List;

    .line 140
    .line 141
    new-instance v5, Lo/n;

    .line 142
    .line 143
    invoke-direct {v5, v8}, Lo/n;-><init>(Lo/m;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    add-int/lit8 v4, v4, 0x1

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_6
    move-object v0, p1

    .line 153
    :cond_7
    invoke-virtual {v1, v3}, Lr/o;->G(I)V

    .line 154
    .line 155
    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :cond_8
    return-object v0
.end method

.method public h(I)Z
    .locals 1

    .line 1
    iget v0, p0, LE/B;->j:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method public i(LT/l;)J
    .locals 7

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr/o;

    .line 4
    .line 5
    iget-object v1, v0, Lr/o;->a:[B

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    invoke-virtual {p1, v1, v2, v3, v2}, LT/l;->x([BIIZ)Z

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Lr/o;->a:[B

    .line 13
    .line 14
    aget-byte v1, v1, v2

    .line 15
    .line 16
    and-int/lit16 v1, v1, 0xff

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    const-wide/high16 v0, -0x8000000000000000L

    .line 21
    .line 22
    return-wide v0

    .line 23
    :cond_0
    const/16 v4, 0x80

    .line 24
    .line 25
    move v5, v2

    .line 26
    :goto_0
    and-int v6, v1, v4

    .line 27
    .line 28
    if-nez v6, :cond_1

    .line 29
    .line 30
    shr-int/lit8 v4, v4, 0x1

    .line 31
    .line 32
    add-int/lit8 v5, v5, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    not-int v4, v4

    .line 36
    and-int/2addr v1, v4

    .line 37
    iget-object v4, v0, Lr/o;->a:[B

    .line 38
    .line 39
    invoke-virtual {p1, v4, v3, v5, v2}, LT/l;->x([BIIZ)Z

    .line 40
    .line 41
    .line 42
    :goto_1
    if-ge v2, v5, :cond_2

    .line 43
    .line 44
    shl-int/lit8 p1, v1, 0x8

    .line 45
    .line 46
    iget-object v1, v0, Lr/o;->a:[B

    .line 47
    .line 48
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    aget-byte v1, v1, v2

    .line 51
    .line 52
    and-int/lit16 v1, v1, 0xff

    .line 53
    .line 54
    add-int/2addr v1, p1

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iget p1, p0, LE/B;->j:I

    .line 57
    .line 58
    add-int/2addr v5, v3

    .line 59
    add-int/2addr v5, p1

    .line 60
    iput v5, p0, LE/B;->j:I

    .line 61
    .line 62
    int-to-long v0, v1

    .line 63
    return-wide v0
.end method

.method public j()Z
    .locals 3

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH/v;

    .line 4
    .line 5
    iget v1, p0, LE/B;->j:I

    .line 6
    .line 7
    iget-boolean v2, v0, LH/v;->z:Z

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, LH/v;->n:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LH/u;

    .line 18
    .line 19
    iget-object v1, v0, LH/u;->c:LL/b0;

    .line 20
    .line 21
    iget-boolean v0, v0, LH/u;->d:Z

    .line 22
    .line 23
    invoke-virtual {v1, v0}, LL/b0;->r(Z)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public k(Ll1/n;Lu/f;I)I
    .locals 3

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH/v;

    .line 4
    .line 5
    iget v1, p0, LE/B;->j:I

    .line 6
    .line 7
    iget-boolean v2, v0, LH/v;->z:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const/4 p1, -0x3

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object v0, v0, LH/v;->n:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LH/u;

    .line 20
    .line 21
    iget-object v1, v0, LH/u;->c:LL/b0;

    .line 22
    .line 23
    iget-boolean v0, v0, LH/u;->d:Z

    .line 24
    .line 25
    invoke-virtual {v1, p1, p2, p3, v0}, LL/b0;->w(Ll1/n;Lu/f;IZ)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public q(Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 0

    .line 1
    invoke-virtual {p2, p1}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureRequired(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public r()I
    .locals 2

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Landroid/media/MediaCodecInfo;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/media/MediaCodecList;

    .line 8
    .line 9
    iget v1, p0, LE/B;->j:I

    .line 10
    .line 11
    invoke-direct {v0, v1}, Landroid/media/MediaCodecList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/media/MediaCodecList;->getCodecInfos()[Landroid/media/MediaCodecInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, [Landroid/media/MediaCodecInfo;

    .line 23
    .line 24
    array-length v0, v0

    .line 25
    return v0
.end method

.method public s(J)I
    .locals 3

    .line 1
    iget-object v0, p0, LE/B;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LH/v;

    .line 4
    .line 5
    iget v1, p0, LE/B;->j:I

    .line 6
    .line 7
    iget-boolean v2, v0, LH/v;->z:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const/4 p1, -0x3

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object v0, v0, LH/v;->n:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LH/u;

    .line 20
    .line 21
    iget-object v1, v0, LH/u;->c:LL/b0;

    .line 22
    .line 23
    iget-boolean v0, v0, LH/u;->d:Z

    .line 24
    .line 25
    invoke-virtual {v1, p1, p2, v0}, LL/b0;->p(JZ)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-virtual {v1, p1}, LL/b0;->B(I)V

    .line 30
    .line 31
    .line 32
    return p1
.end method

.method public x(Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 0

    .line 1
    invoke-virtual {p3, p1}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public y()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
