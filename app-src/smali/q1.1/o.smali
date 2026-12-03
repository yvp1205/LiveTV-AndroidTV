.class public abstract Lq1/o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lq1/p;

.field public final b:Lio/flutter/view/TextureRegistry$SurfaceProducer;

.field public c:LL/F;

.field public final d:Lv/p;


# direct methods
.method public constructor <init>(Lq1/p;Lo/w;LT/L;Lio/flutter/view/TextureRegistry$SurfaceProducer;Lr1/d;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p1

    .line 11
    .line 12
    iput-object v3, v0, Lq1/o;->a:Lq1/p;

    .line 13
    .line 14
    iput-object v1, v0, Lq1/o;->b:Lio/flutter/view/TextureRegistry$SurfaceProducer;

    .line 15
    .line 16
    iget v3, v2, Lr1/d;->a:I

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    packed-switch v3, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    iget-object v3, v2, Lr1/d;->b:Landroid/content/Context;

    .line 23
    .line 24
    iget-object v2, v2, Lr1/d;->c:LZ/d;

    .line 25
    .line 26
    new-instance v5, Lv/n;

    .line 27
    .line 28
    invoke-direct {v5, v3}, Lv/n;-><init>(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v3}, LZ/d;->b(Landroid/content/Context;)LL/B;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-boolean v3, v5, Lv/n;->q:Z

    .line 36
    .line 37
    xor-int/2addr v3, v4

    .line 38
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 39
    .line 40
    .line 41
    new-instance v3, LL/o;

    .line 42
    .line 43
    invoke-direct {v3, v2, v4}, LL/o;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    iput-object v3, v5, Lv/n;->d:LR0/h;

    .line 47
    .line 48
    iget-boolean v2, v5, Lv/n;->q:Z

    .line 49
    .line 50
    xor-int/2addr v2, v4

    .line 51
    invoke-static {v2}, Lr/k;->g(Z)V

    .line 52
    .line 53
    .line 54
    iput-boolean v4, v5, Lv/n;->q:Z

    .line 55
    .line 56
    sget v2, Lr/w;->a:I

    .line 57
    .line 58
    new-instance v2, Lv/D;

    .line 59
    .line 60
    invoke-direct {v2, v5}, Lv/D;-><init>(Lv/n;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    move-object v6, v2

    .line 64
    goto :goto_1

    .line 65
    :pswitch_0
    iget-object v3, v2, Lr1/d;->b:Landroid/content/Context;

    .line 66
    .line 67
    iget-object v2, v2, Lr1/d;->c:LZ/d;

    .line 68
    .line 69
    new-instance v5, Lv/n;

    .line 70
    .line 71
    invoke-direct {v5, v3}, Lv/n;-><init>(Landroid/content/Context;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v3}, LZ/d;->b(Landroid/content/Context;)LL/B;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iget-boolean v3, v5, Lv/n;->q:Z

    .line 79
    .line 80
    xor-int/2addr v3, v4

    .line 81
    invoke-static {v3}, Lr/k;->g(Z)V

    .line 82
    .line 83
    .line 84
    new-instance v3, LL/o;

    .line 85
    .line 86
    invoke-direct {v3, v2, v4}, LL/o;-><init>(Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    iput-object v3, v5, Lv/n;->d:LR0/h;

    .line 90
    .line 91
    iget-boolean v2, v5, Lv/n;->q:Z

    .line 92
    .line 93
    xor-int/2addr v2, v4

    .line 94
    invoke-static {v2}, Lr/k;->g(Z)V

    .line 95
    .line 96
    .line 97
    iput-boolean v4, v5, Lv/n;->q:Z

    .line 98
    .line 99
    sget v2, Lr/w;->a:I

    .line 100
    .line 101
    new-instance v2, Lv/D;

    .line 102
    .line 103
    invoke-direct {v2, v5}, Lv/D;-><init>(Lv/n;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :goto_1
    iput-object v6, v0, Lq1/o;->d:Lv/p;

    .line 108
    .line 109
    invoke-static/range {p2 .. p2}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v6}, Lv/D;->D()V

    .line 114
    .line 115
    .line 116
    new-instance v3, Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 119
    .line 120
    .line 121
    const/4 v5, 0x0

    .line 122
    move v7, v5

    .line 123
    :goto_2
    iget v8, v2, LS0/Z;->m:I

    .line 124
    .line 125
    if-ge v7, v8, :cond_0

    .line 126
    .line 127
    invoke-virtual {v2, v7}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    check-cast v8, Lo/w;

    .line 132
    .line 133
    iget-object v9, v6, Lv/D;->q:LL/B;

    .line 134
    .line 135
    invoke-interface {v9, v8}, LL/B;->c(Lo/w;)LL/a;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    add-int/lit8 v7, v7, 0x1

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_0
    invoke-virtual {v6}, Lv/D;->D()V

    .line 146
    .line 147
    .line 148
    iget-object v2, v6, Lv/D;->b0:Lv/b0;

    .line 149
    .line 150
    invoke-virtual {v6, v2}, Lv/D;->m(Lv/b0;)I

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, Lv/D;->j()J

    .line 154
    .line 155
    .line 156
    iget v2, v6, Lv/D;->D:I

    .line 157
    .line 158
    add-int/2addr v2, v4

    .line 159
    iput v2, v6, Lv/D;->D:I

    .line 160
    .line 161
    iget-object v2, v6, Lv/D;->o:Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-nez v7, :cond_5

    .line 168
    .line 169
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    add-int/lit8 v8, v7, -0x1

    .line 174
    .line 175
    :goto_3
    if-ltz v8, :cond_1

    .line 176
    .line 177
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    add-int/lit8 v8, v8, -0x1

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_1
    iget-object v8, v6, Lv/D;->H:LL/f0;

    .line 184
    .line 185
    iget-object v9, v8, LL/f0;->b:[I

    .line 186
    .line 187
    array-length v10, v9

    .line 188
    sub-int/2addr v10, v7

    .line 189
    new-array v10, v10, [I

    .line 190
    .line 191
    move v11, v5

    .line 192
    move v12, v11

    .line 193
    :goto_4
    array-length v13, v9

    .line 194
    if-ge v11, v13, :cond_4

    .line 195
    .line 196
    aget v13, v9, v11

    .line 197
    .line 198
    if-ltz v13, :cond_2

    .line 199
    .line 200
    if-ge v13, v7, :cond_2

    .line 201
    .line 202
    add-int/lit8 v12, v12, 0x1

    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_2
    sub-int v14, v11, v12

    .line 206
    .line 207
    if-ltz v13, :cond_3

    .line 208
    .line 209
    sub-int/2addr v13, v7

    .line 210
    :cond_3
    aput v13, v10, v14

    .line 211
    .line 212
    :goto_5
    add-int/lit8 v11, v11, 0x1

    .line 213
    .line 214
    goto :goto_4

    .line 215
    :cond_4
    new-instance v7, LL/f0;

    .line 216
    .line 217
    new-instance v9, Ljava/util/Random;

    .line 218
    .line 219
    iget-object v8, v8, LL/f0;->a:Ljava/util/Random;

    .line 220
    .line 221
    invoke-virtual {v8}, Ljava/util/Random;->nextLong()J

    .line 222
    .line 223
    .line 224
    move-result-wide v11

    .line 225
    invoke-direct {v9, v11, v12}, Ljava/util/Random;-><init>(J)V

    .line 226
    .line 227
    .line 228
    invoke-direct {v7, v10, v9}, LL/f0;-><init>([ILjava/util/Random;)V

    .line 229
    .line 230
    .line 231
    iput-object v7, v6, Lv/D;->H:LL/f0;

    .line 232
    .line 233
    :cond_5
    new-instance v14, Ljava/util/ArrayList;

    .line 234
    .line 235
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 236
    .line 237
    .line 238
    move v7, v5

    .line 239
    :goto_6
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    if-ge v7, v8, :cond_6

    .line 244
    .line 245
    new-instance v8, Lv/Z;

    .line 246
    .line 247
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    check-cast v9, LL/a;

    .line 252
    .line 253
    iget-boolean v10, v6, Lv/D;->p:Z

    .line 254
    .line 255
    invoke-direct {v8, v9, v10}, Lv/Z;-><init>(LL/a;Z)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    new-instance v9, Lv/C;

    .line 262
    .line 263
    iget-object v10, v8, Lv/Z;->b:Ljava/lang/Object;

    .line 264
    .line 265
    iget-object v8, v8, Lv/Z;->a:LL/y;

    .line 266
    .line 267
    invoke-direct {v9, v10, v8}, Lv/C;-><init>(Ljava/lang/Object;LL/y;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2, v7, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    add-int/lit8 v7, v7, 0x1

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_6
    iget-object v3, v6, Lv/D;->H:LL/f0;

    .line 277
    .line 278
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    invoke-virtual {v3, v7}, LL/f0;->a(I)LL/f0;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    iput-object v3, v6, Lv/D;->H:LL/f0;

    .line 287
    .line 288
    new-instance v3, Lv/f0;

    .line 289
    .line 290
    iget-object v7, v6, Lv/D;->H:LL/f0;

    .line 291
    .line 292
    invoke-direct {v3, v2, v7}, Lv/f0;-><init>(Ljava/util/ArrayList;LL/f0;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v3}, Lo/O;->p()Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    const/4 v7, -0x1

    .line 300
    iget v8, v3, Lv/f0;->d:I

    .line 301
    .line 302
    if-nez v2, :cond_8

    .line 303
    .line 304
    if-ge v7, v8, :cond_7

    .line 305
    .line 306
    goto :goto_7

    .line 307
    :cond_7
    new-instance v1, LM1/m;

    .line 308
    .line 309
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 310
    .line 311
    .line 312
    throw v1

    .line 313
    :cond_8
    :goto_7
    invoke-virtual {v3, v5}, Lv/f0;->a(Z)I

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    iget-object v9, v6, Lv/D;->b0:Lv/b0;

    .line 318
    .line 319
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    invoke-virtual {v6, v3, v2, v10, v11}, Lv/D;->s(Lo/O;IJ)Landroid/util/Pair;

    .line 325
    .line 326
    .line 327
    move-result-object v12

    .line 328
    invoke-virtual {v6, v9, v3, v12}, Lv/D;->r(Lv/b0;Lo/O;Landroid/util/Pair;)Lv/b0;

    .line 329
    .line 330
    .line 331
    move-result-object v9

    .line 332
    iget v12, v9, Lv/b0;->e:I

    .line 333
    .line 334
    const/16 v19, 0x2

    .line 335
    .line 336
    if-eq v2, v7, :cond_b

    .line 337
    .line 338
    if-eq v12, v4, :cond_b

    .line 339
    .line 340
    invoke-virtual {v3}, Lo/O;->p()Z

    .line 341
    .line 342
    .line 343
    move-result v3

    .line 344
    if-nez v3, :cond_a

    .line 345
    .line 346
    if-lt v2, v8, :cond_9

    .line 347
    .line 348
    goto :goto_8

    .line 349
    :cond_9
    move/from16 v12, v19

    .line 350
    .line 351
    goto :goto_9

    .line 352
    :cond_a
    :goto_8
    const/4 v12, 0x4

    .line 353
    :cond_b
    :goto_9
    invoke-virtual {v9, v12}, Lv/b0;->g(I)Lv/b0;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    invoke-static {v10, v11}, Lr/w;->J(J)J

    .line 358
    .line 359
    .line 360
    move-result-wide v17

    .line 361
    iget-object v15, v6, Lv/D;->H:LL/f0;

    .line 362
    .line 363
    iget-object v8, v6, Lv/D;->k:Lv/J;

    .line 364
    .line 365
    iget-object v8, v8, Lv/J;->r:Lr/s;

    .line 366
    .line 367
    new-instance v13, Lv/F;

    .line 368
    .line 369
    move/from16 v16, v2

    .line 370
    .line 371
    invoke-direct/range {v13 .. v18}, Lv/F;-><init>(Ljava/util/ArrayList;LL/f0;IJ)V

    .line 372
    .line 373
    .line 374
    const/16 v2, 0x11

    .line 375
    .line 376
    invoke-virtual {v8, v2, v13}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-virtual {v2}, Lr/r;->b()V

    .line 381
    .line 382
    .line 383
    iget-object v2, v6, Lv/D;->b0:Lv/b0;

    .line 384
    .line 385
    iget-object v2, v2, Lv/b0;->b:LL/C;

    .line 386
    .line 387
    iget-object v2, v2, LL/C;->a:Ljava/lang/Object;

    .line 388
    .line 389
    iget-object v8, v3, Lv/b0;->b:LL/C;

    .line 390
    .line 391
    iget-object v8, v8, LL/C;->a:Ljava/lang/Object;

    .line 392
    .line 393
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v2

    .line 397
    if-nez v2, :cond_c

    .line 398
    .line 399
    iget-object v2, v6, Lv/D;->b0:Lv/b0;

    .line 400
    .line 401
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 402
    .line 403
    invoke-virtual {v2}, Lo/O;->p()Z

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    if-nez v2, :cond_c

    .line 408
    .line 409
    move v9, v4

    .line 410
    goto :goto_a

    .line 411
    :cond_c
    move v9, v5

    .line 412
    :goto_a
    invoke-virtual {v6, v3}, Lv/D;->k(Lv/b0;)J

    .line 413
    .line 414
    .line 415
    move-result-wide v11

    .line 416
    const/4 v13, -0x1

    .line 417
    const/4 v8, 0x0

    .line 418
    const/4 v10, 0x4

    .line 419
    move v2, v7

    .line 420
    move-object v7, v3

    .line 421
    invoke-virtual/range {v6 .. v13}, Lv/D;->B(Lv/b0;IZIJI)V

    .line 422
    .line 423
    .line 424
    iget-object v3, v0, Lq1/o;->d:Lv/p;

    .line 425
    .line 426
    check-cast v3, Lv/D;

    .line 427
    .line 428
    invoke-virtual {v3}, Lv/D;->u()V

    .line 429
    .line 430
    .line 431
    iget-object v3, v0, Lq1/o;->d:Lv/p;

    .line 432
    .line 433
    invoke-virtual {v0, v3, v1}, Lq1/o;->a(Lv/p;Lio/flutter/view/TextureRegistry$SurfaceProducer;)Lq1/a;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    check-cast v3, Lv/D;

    .line 438
    .line 439
    iget-object v3, v3, Lv/D;->l:Lr/j;

    .line 440
    .line 441
    invoke-virtual {v3, v1}, Lr/j;->a(Ljava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    iget-object v1, v0, Lq1/o;->d:Lv/p;

    .line 445
    .line 446
    move-object/from16 v3, p3

    .line 447
    .line 448
    iget-boolean v3, v3, LT/L;->a:Z

    .line 449
    .line 450
    new-instance v5, Lo/c;

    .line 451
    .line 452
    const/4 v6, 0x3

    .line 453
    invoke-direct {v5, v6}, Lo/c;-><init>(I)V

    .line 454
    .line 455
    .line 456
    check-cast v1, Lv/D;

    .line 457
    .line 458
    iget-object v7, v1, Lv/D;->y:Lv/e;

    .line 459
    .line 460
    iget-object v8, v1, Lv/D;->l:Lr/j;

    .line 461
    .line 462
    invoke-virtual {v1}, Lv/D;->D()V

    .line 463
    .line 464
    .line 465
    iget-boolean v9, v1, Lv/D;->Y:Z

    .line 466
    .line 467
    if-eqz v9, :cond_d

    .line 468
    .line 469
    return-void

    .line 470
    :cond_d
    iget-object v9, v1, Lv/D;->S:Lo/c;

    .line 471
    .line 472
    invoke-static {v9, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v9

    .line 476
    if-nez v9, :cond_e

    .line 477
    .line 478
    iput-object v5, v1, Lv/D;->S:Lo/c;

    .line 479
    .line 480
    invoke-virtual {v1, v4, v6, v5}, Lv/D;->w(IILjava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    new-instance v6, LE/w;

    .line 484
    .line 485
    const/16 v9, 0xe

    .line 486
    .line 487
    invoke-direct {v6, v5, v9}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 488
    .line 489
    .line 490
    const/16 v9, 0x14

    .line 491
    .line 492
    invoke-virtual {v8, v9, v6}, Lr/j;->c(ILr/g;)V

    .line 493
    .line 494
    .line 495
    :cond_e
    if-nez v3, :cond_f

    .line 496
    .line 497
    move-object v3, v5

    .line 498
    goto :goto_b

    .line 499
    :cond_f
    const/4 v3, 0x0

    .line 500
    :goto_b
    invoke-virtual {v7, v3}, Lv/e;->b(Lo/c;)V

    .line 501
    .line 502
    .line 503
    iget-object v3, v1, Lv/D;->h:LO/w;

    .line 504
    .line 505
    invoke-virtual {v3, v5}, LO/w;->a(Lo/c;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v1}, Lv/D;->o()Z

    .line 509
    .line 510
    .line 511
    move-result v3

    .line 512
    invoke-virtual {v1}, Lv/D;->D()V

    .line 513
    .line 514
    .line 515
    iget-object v5, v1, Lv/D;->b0:Lv/b0;

    .line 516
    .line 517
    iget v5, v5, Lv/b0;->e:I

    .line 518
    .line 519
    invoke-virtual {v7, v5, v3}, Lv/e;->d(IZ)I

    .line 520
    .line 521
    .line 522
    move-result v5

    .line 523
    if-ne v5, v2, :cond_10

    .line 524
    .line 525
    move/from16 v4, v19

    .line 526
    .line 527
    :cond_10
    invoke-virtual {v1, v5, v4, v3}, Lv/D;->A(IIZ)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v8}, Lr/j;->b()V

    .line 531
    .line 532
    .line 533
    return-void

    .line 534
    nop

    .line 535
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public static e(Ll1/f;Ljava/lang/String;Lq1/o;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, ""

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "."

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    new-instance v0, LC/p;

    .line 17
    .line 18
    const-string v1, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setLooping"

    .line 19
    .line 20
    invoke-static {v1, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v2, Lq1/f;->d:Lq1/f;

    .line 25
    .line 26
    invoke-direct {v0, p0, v1, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    new-instance v3, Lq1/k;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct {v3, p2, v4}, Lq1/k;-><init>(Lq1/o;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v0, v1}, LC/p;->w(Ll1/b;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    new-instance v0, LC/p;

    .line 46
    .line 47
    const-string v3, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setVolume"

    .line 48
    .line 49
    invoke-static {v3, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-direct {v0, p0, v3, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 54
    .line 55
    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    new-instance v3, Lq1/k;

    .line 59
    .line 60
    const/4 v4, 0x1

    .line 61
    invoke-direct {v3, p2, v4}, Lq1/k;-><init>(Lq1/o;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    invoke-virtual {v0, v1}, LC/p;->w(Ll1/b;)V

    .line 69
    .line 70
    .line 71
    :goto_2
    new-instance v0, LC/p;

    .line 72
    .line 73
    const-string v3, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setPlaybackSpeed"

    .line 74
    .line 75
    invoke-static {v3, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-direct {v0, p0, v3, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 80
    .line 81
    .line 82
    if-eqz p2, :cond_3

    .line 83
    .line 84
    new-instance v3, Lq1/k;

    .line 85
    .line 86
    const/4 v4, 0x2

    .line 87
    invoke-direct {v3, p2, v4}, Lq1/k;-><init>(Lq1/o;I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    invoke-virtual {v0, v1}, LC/p;->w(Ll1/b;)V

    .line 95
    .line 96
    .line 97
    :goto_3
    new-instance v0, LC/p;

    .line 98
    .line 99
    const-string v3, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.play"

    .line 100
    .line 101
    invoke-static {v3, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-direct {v0, p0, v3, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 106
    .line 107
    .line 108
    if-eqz p2, :cond_4

    .line 109
    .line 110
    new-instance v3, Lq1/k;

    .line 111
    .line 112
    const/4 v4, 0x3

    .line 113
    invoke-direct {v3, p2, v4}, Lq1/k;-><init>(Lq1/o;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_4
    invoke-virtual {v0, v1}, LC/p;->w(Ll1/b;)V

    .line 121
    .line 122
    .line 123
    :goto_4
    new-instance v0, LC/p;

    .line 124
    .line 125
    const-string v3, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.pause"

    .line 126
    .line 127
    invoke-static {v3, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-direct {v0, p0, v3, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 132
    .line 133
    .line 134
    if-eqz p2, :cond_5

    .line 135
    .line 136
    new-instance v3, Lq1/k;

    .line 137
    .line 138
    const/4 v4, 0x4

    .line 139
    invoke-direct {v3, p2, v4}, Lq1/k;-><init>(Lq1/o;I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 143
    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_5
    invoke-virtual {v0, v1}, LC/p;->w(Ll1/b;)V

    .line 147
    .line 148
    .line 149
    :goto_5
    new-instance v0, LC/p;

    .line 150
    .line 151
    const-string v3, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.seekTo"

    .line 152
    .line 153
    invoke-static {v3, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-direct {v0, p0, v3, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 158
    .line 159
    .line 160
    if-eqz p2, :cond_6

    .line 161
    .line 162
    new-instance v3, Lq1/k;

    .line 163
    .line 164
    const/4 v4, 0x5

    .line 165
    invoke-direct {v3, p2, v4}, Lq1/k;-><init>(Lq1/o;I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v3}, LC/p;->w(Ll1/b;)V

    .line 169
    .line 170
    .line 171
    goto :goto_6

    .line 172
    :cond_6
    invoke-virtual {v0, v1}, LC/p;->w(Ll1/b;)V

    .line 173
    .line 174
    .line 175
    :goto_6
    new-instance v0, LC/p;

    .line 176
    .line 177
    const-string v3, "dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getPlaybackState"

    .line 178
    .line 179
    invoke-static {v3, p1}, LB/z;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-direct {v0, p0, p1, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 184
    .line 185
    .line 186
    if-eqz p2, :cond_7

    .line 187
    .line 188
    new-instance p0, Lq1/k;

    .line 189
    .line 190
    const/4 p1, 0x6

    .line 191
    invoke-direct {p0, p2, p1}, Lq1/k;-><init>(Lq1/o;I)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, p0}, LC/p;->w(Ll1/b;)V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_7
    invoke-virtual {v0, v1}, LC/p;->w(Ll1/b;)V

    .line 199
    .line 200
    .line 201
    return-void
.end method


# virtual methods
.method public abstract a(Lv/p;Lio/flutter/view/TextureRegistry$SurfaceProducer;)Lq1/a;
.end method

.method public b()V
    .locals 8

    .line 1
    iget-object v0, p0, Lq1/o;->c:LL/F;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, LL/F;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v2, Ll1/f;

    .line 9
    .line 10
    iget-object v0, v0, LL/F;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v2, v0, v1}, Lq1/o;->e(Ll1/f;Ljava/lang/String;Lq1/o;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lq1/o;->d:Lv/p;

    .line 18
    .line 19
    check-cast v0, Lv/D;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const-string v2, "ExoPlayerImpl"

    .line 25
    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v4, "Release "

    .line 29
    .line 30
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v4, " [AndroidXMedia3/1.5.1] ["

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    sget-object v4, Lr/w;->e:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v4, "] ["

    .line 55
    .line 56
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    sget-object v4, Lo/x;->a:Ljava/util/HashSet;

    .line 60
    .line 61
    const-class v4, Lo/x;

    .line 62
    .line 63
    monitor-enter v4

    .line 64
    :try_start_0
    sget-object v5, Lo/x;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 65
    .line 66
    monitor-exit v4

    .line 67
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v4, "]"

    .line 71
    .line 72
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-static {v2, v3}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Lv/D;->D()V

    .line 83
    .line 84
    .line 85
    iget-object v2, v0, Lv/D;->x:LB/f;

    .line 86
    .line 87
    invoke-virtual {v2}, LB/f;->b()V

    .line 88
    .line 89
    .line 90
    iget-object v2, v0, Lv/D;->z:Lk1/c;

    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    iget-object v2, v0, Lv/D;->A:Lk1/c;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    iget-object v2, v0, Lv/D;->y:Lv/e;

    .line 101
    .line 102
    iput-object v1, v2, Lv/e;->c:Lv/A;

    .line 103
    .line 104
    invoke-virtual {v2}, Lv/e;->a()V

    .line 105
    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    invoke-virtual {v2, v3}, Lv/e;->c(I)V

    .line 109
    .line 110
    .line 111
    iget-object v2, v0, Lv/D;->k:Lv/J;

    .line 112
    .line 113
    monitor-enter v2

    .line 114
    :try_start_1
    iget-boolean v4, v2, Lv/J;->L:Z

    .line 115
    .line 116
    const/4 v5, 0x1

    .line 117
    if-nez v4, :cond_2

    .line 118
    .line 119
    iget-object v4, v2, Lv/J;->t:Landroid/os/Looper;

    .line 120
    .line 121
    invoke-virtual {v4}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v4}, Ljava/lang/Thread;->isAlive()Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-nez v4, :cond_1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_1
    iget-object v4, v2, Lv/J;->r:Lr/s;

    .line 133
    .line 134
    const/4 v6, 0x7

    .line 135
    invoke-virtual {v4, v6}, Lr/s;->e(I)Z

    .line 136
    .line 137
    .line 138
    new-instance v4, LL/o;

    .line 139
    .line 140
    const/4 v6, 0x2

    .line 141
    invoke-direct {v4, v2, v6}, LL/o;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    iget-wide v6, v2, Lv/J;->E:J

    .line 145
    .line 146
    invoke-virtual {v2, v4, v6, v7}, Lv/J;->n0(LL/o;J)V

    .line 147
    .line 148
    .line 149
    iget-boolean v4, v2, Lv/J;->L:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 150
    .line 151
    monitor-exit v2

    .line 152
    goto :goto_1

    .line 153
    :catchall_0
    move-exception v0

    .line 154
    goto/16 :goto_5

    .line 155
    .line 156
    :cond_2
    :goto_0
    monitor-exit v2

    .line 157
    move v4, v5

    .line 158
    :goto_1
    if-nez v4, :cond_3

    .line 159
    .line 160
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 161
    .line 162
    new-instance v4, Lv/t;

    .line 163
    .line 164
    invoke-direct {v4, v3}, Lv/t;-><init>(I)V

    .line 165
    .line 166
    .line 167
    const/16 v3, 0xa

    .line 168
    .line 169
    invoke-virtual {v2, v3, v4}, Lr/j;->e(ILr/g;)V

    .line 170
    .line 171
    .line 172
    :cond_3
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 173
    .line 174
    invoke-virtual {v2}, Lr/j;->d()V

    .line 175
    .line 176
    .line 177
    iget-object v2, v0, Lv/D;->i:Lr/s;

    .line 178
    .line 179
    iget-object v2, v2, Lr/s;->a:Landroid/os/Handler;

    .line 180
    .line 181
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    iget-object v2, v0, Lv/D;->t:LP/d;

    .line 185
    .line 186
    iget-object v3, v0, Lv/D;->r:Lw/c;

    .line 187
    .line 188
    check-cast v2, LP/h;

    .line 189
    .line 190
    iget-object v2, v2, LP/h;->b:LA/c;

    .line 191
    .line 192
    iget-object v2, v2, LA/c;->k:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 195
    .line 196
    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    :cond_4
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    if-eqz v6, :cond_5

    .line 205
    .line 206
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    check-cast v6, LP/c;

    .line 211
    .line 212
    iget-object v7, v6, LP/c;->b:Lw/c;

    .line 213
    .line 214
    if-ne v7, v3, :cond_4

    .line 215
    .line 216
    iput-boolean v5, v6, LP/c;->c:Z

    .line 217
    .line 218
    invoke-virtual {v2, v6}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_5
    iget-object v2, v0, Lv/D;->b0:Lv/b0;

    .line 223
    .line 224
    iget-boolean v3, v2, Lv/b0;->p:Z

    .line 225
    .line 226
    if-eqz v3, :cond_6

    .line 227
    .line 228
    invoke-virtual {v2}, Lv/b0;->a()Lv/b0;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    iput-object v2, v0, Lv/D;->b0:Lv/b0;

    .line 233
    .line 234
    :cond_6
    iget-object v2, v0, Lv/D;->b0:Lv/b0;

    .line 235
    .line 236
    invoke-virtual {v2, v5}, Lv/b0;->g(I)Lv/b0;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    iput-object v2, v0, Lv/D;->b0:Lv/b0;

    .line 241
    .line 242
    iget-object v3, v2, Lv/b0;->b:LL/C;

    .line 243
    .line 244
    invoke-virtual {v2, v3}, Lv/b0;->b(LL/C;)Lv/b0;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    iput-object v2, v0, Lv/D;->b0:Lv/b0;

    .line 249
    .line 250
    iget-wide v3, v2, Lv/b0;->s:J

    .line 251
    .line 252
    iput-wide v3, v2, Lv/b0;->q:J

    .line 253
    .line 254
    iget-object v2, v0, Lv/D;->b0:Lv/b0;

    .line 255
    .line 256
    const-wide/16 v3, 0x0

    .line 257
    .line 258
    iput-wide v3, v2, Lv/b0;->r:J

    .line 259
    .line 260
    iget-object v2, v0, Lv/D;->r:Lw/c;

    .line 261
    .line 262
    iget-object v3, v2, Lw/c;->h:Lr/s;

    .line 263
    .line 264
    invoke-static {v3}, Lr/k;->h(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    new-instance v4, LB/r;

    .line 268
    .line 269
    const/16 v6, 0x9

    .line 270
    .line 271
    invoke-direct {v4, v2, v6}, LB/r;-><init>(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3, v4}, Lr/s;->c(Ljava/lang/Runnable;)Z

    .line 275
    .line 276
    .line 277
    iget-object v2, v0, Lv/D;->h:LO/w;

    .line 278
    .line 279
    check-cast v2, LO/r;

    .line 280
    .line 281
    iget-object v3, v2, LO/r;->c:Ljava/lang/Object;

    .line 282
    .line 283
    monitor-enter v3

    .line 284
    :try_start_2
    sget v4, Lr/w;->a:I

    .line 285
    .line 286
    const/16 v6, 0x20

    .line 287
    .line 288
    if-lt v4, v6, :cond_8

    .line 289
    .line 290
    iget-object v4, v2, LO/r;->g:LO/m;

    .line 291
    .line 292
    if-eqz v4, :cond_8

    .line 293
    .line 294
    iget-object v6, v4, LO/m;->d:LO/l;

    .line 295
    .line 296
    if-eqz v6, :cond_8

    .line 297
    .line 298
    iget-object v7, v4, LO/m;->c:Landroid/os/Handler;

    .line 299
    .line 300
    if-nez v7, :cond_7

    .line 301
    .line 302
    goto :goto_3

    .line 303
    :cond_7
    iget-object v7, v4, LO/m;->a:Landroid/media/Spatializer;

    .line 304
    .line 305
    invoke-static {v7, v6}, LO/k;->d(Landroid/media/Spatializer;LO/l;)V

    .line 306
    .line 307
    .line 308
    iget-object v6, v4, LO/m;->c:Landroid/os/Handler;

    .line 309
    .line 310
    invoke-virtual {v6, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    iput-object v1, v4, LO/m;->c:Landroid/os/Handler;

    .line 314
    .line 315
    iput-object v1, v4, LO/m;->d:LO/l;

    .line 316
    .line 317
    goto :goto_3

    .line 318
    :catchall_1
    move-exception v0

    .line 319
    goto :goto_4

    .line 320
    :cond_8
    :goto_3
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 321
    iput-object v1, v2, LO/w;->a:Lv/J;

    .line 322
    .line 323
    iput-object v1, v2, LO/w;->b:LP/d;

    .line 324
    .line 325
    invoke-virtual {v0}, Lv/D;->v()V

    .line 326
    .line 327
    .line 328
    iget-object v2, v0, Lv/D;->N:Landroid/view/Surface;

    .line 329
    .line 330
    if-eqz v2, :cond_9

    .line 331
    .line 332
    invoke-virtual {v2}, Landroid/view/Surface;->release()V

    .line 333
    .line 334
    .line 335
    iput-object v1, v0, Lv/D;->N:Landroid/view/Surface;

    .line 336
    .line 337
    :cond_9
    sget v1, Lq/c;->b:I

    .line 338
    .line 339
    iput-boolean v5, v0, Lv/D;->Y:Z

    .line 340
    .line 341
    return-void

    .line 342
    :goto_4
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 343
    throw v0

    .line 344
    :goto_5
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 345
    throw v0

    .line 346
    :catchall_2
    move-exception v0

    .line 347
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 348
    throw v0
.end method

.method public final c(Ljava/lang/Boolean;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p1, v0

    .line 11
    :goto_0
    iget-object v1, p0, Lq1/o;->d:Lv/p;

    .line 12
    .line 13
    check-cast v1, Lv/D;

    .line 14
    .line 15
    iget-object v2, v1, Lv/D;->l:Lr/j;

    .line 16
    .line 17
    invoke-virtual {v1}, Lv/D;->D()V

    .line 18
    .line 19
    .line 20
    iget v3, v1, Lv/D;->C:I

    .line 21
    .line 22
    if-eq v3, p1, :cond_1

    .line 23
    .line 24
    iput p1, v1, Lv/D;->C:I

    .line 25
    .line 26
    iget-object v3, v1, Lv/D;->k:Lv/J;

    .line 27
    .line 28
    iget-object v3, v3, Lv/J;->r:Lr/s;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lr/s;->b()Lr/r;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget-object v3, v3, Lr/s;->a:Landroid/os/Handler;

    .line 38
    .line 39
    const/16 v5, 0xb

    .line 40
    .line 41
    invoke-virtual {v3, v5, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, v4, Lr/r;->a:Landroid/os/Message;

    .line 46
    .line 47
    invoke-virtual {v4}, Lr/r;->b()V

    .line 48
    .line 49
    .line 50
    new-instance v0, Lv/w;

    .line 51
    .line 52
    invoke-direct {v0, p1}, Lv/w;-><init>(I)V

    .line 53
    .line 54
    .line 55
    const/16 p1, 0x8

    .line 56
    .line 57
    invoke-virtual {v2, p1, v0}, Lr/j;->c(ILr/g;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Lv/D;->z()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Lr/j;->b()V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method

.method public final d(Ljava/lang/Double;)V
    .locals 9

    .line 1
    new-instance v0, Lo/F;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Double;->floatValue()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-direct {v0, p1}, Lo/F;-><init>(F)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lq1/o;->d:Lv/p;

    .line 11
    .line 12
    move-object v1, p1

    .line 13
    check-cast v1, Lv/D;

    .line 14
    .line 15
    invoke-virtual {v1}, Lv/D;->D()V

    .line 16
    .line 17
    .line 18
    iget-object p1, v1, Lv/D;->b0:Lv/b0;

    .line 19
    .line 20
    iget-object p1, p1, Lv/b0;->o:Lo/F;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lo/F;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object p1, v1, Lv/D;->b0:Lv/b0;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lv/b0;->f(Lo/F;)Lv/b0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget p1, v1, Lv/D;->D:I

    .line 36
    .line 37
    add-int/lit8 p1, p1, 0x1

    .line 38
    .line 39
    iput p1, v1, Lv/D;->D:I

    .line 40
    .line 41
    iget-object p1, v1, Lv/D;->k:Lv/J;

    .line 42
    .line 43
    iget-object p1, p1, Lv/J;->r:Lr/s;

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-virtual {p1, v3, v0}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Lr/r;->b()V

    .line 51
    .line 52
    .line 53
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    const/4 v8, -0x1

    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x5

    .line 62
    invoke-virtual/range {v1 .. v8}, Lv/D;->B(Lv/b0;IZIJI)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final f(Ljava/lang/Double;)V
    .locals 4

    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(DD)D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    double-to-float p1, v0

    .line 18
    iget-object v0, p0, Lq1/o;->d:Lv/p;

    .line 19
    .line 20
    check-cast v0, Lv/D;

    .line 21
    .line 22
    invoke-virtual {v0}, Lv/D;->D()V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/high16 v2, 0x3f800000    # 1.0f

    .line 27
    .line 28
    invoke-static {p1, v1, v2}, Lr/w;->h(FFF)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget v1, v0, Lv/D;->T:F

    .line 33
    .line 34
    cmpl-float v1, v1, p1

    .line 35
    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iput p1, v0, Lv/D;->T:F

    .line 40
    .line 41
    iget-object v1, v0, Lv/D;->y:Lv/e;

    .line 42
    .line 43
    iget v1, v1, Lv/e;->g:F

    .line 44
    .line 45
    mul-float/2addr v1, p1

    .line 46
    const/4 v2, 0x2

    .line 47
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v3, 0x1

    .line 52
    invoke-virtual {v0, v3, v2, v1}, Lv/D;->w(IILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, v0, Lv/D;->l:Lr/j;

    .line 56
    .line 57
    new-instance v1, Lv/v;

    .line 58
    .line 59
    invoke-direct {v1, p1}, Lv/v;-><init>(F)V

    .line 60
    .line 61
    .line 62
    const/16 p1, 0x16

    .line 63
    .line 64
    invoke-virtual {v0, p1, v1}, Lr/j;->e(ILr/g;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
