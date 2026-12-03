.class public final LH/z;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LH/n;

.field public final b:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LH/r;LH/c;Landroid/net/Uri;)V
    .locals 41

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v3, v2, LH/c;->i:LS0/e0;

    .line 7
    .line 8
    const-string v4, "control"

    .line 9
    .line 10
    invoke-virtual {v3, v4}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    const-string v6, "missing attribute control"

    .line 15
    .line 16
    invoke-static {v6, v5}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    new-instance v5, Lo/m;

    .line 20
    .line 21
    invoke-direct {v5}, Lo/m;-><init>()V

    .line 22
    .line 23
    .line 24
    iget v6, v2, LH/c;->e:I

    .line 25
    .line 26
    iget-object v7, v2, LH/c;->j:LH/b;

    .line 27
    .line 28
    if-lez v6, :cond_0

    .line 29
    .line 30
    iput v6, v5, Lo/m;->h:I

    .line 31
    .line 32
    :cond_0
    iget v10, v7, LH/b;->a:I

    .line 33
    .line 34
    iget-object v13, v7, LH/b;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v13}, La/a;->U(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    const/16 v16, 0x9

    .line 48
    .line 49
    const/16 v17, 0x7

    .line 50
    .line 51
    const/16 v18, 0x5

    .line 52
    .line 53
    const-string v12, "L16"

    .line 54
    .line 55
    const-string v14, "L8"

    .line 56
    .line 57
    const-string v15, "MP4A-LATM"

    .line 58
    .line 59
    const/16 v21, 0x8

    .line 60
    .line 61
    sparse-switch v8, :sswitch_data_0

    .line 62
    .line 63
    .line 64
    :goto_0
    const/4 v6, -0x1

    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :sswitch_0
    const-string v8, "H263-2000"

    .line 68
    .line 69
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/16 v6, 0x10

    .line 77
    .line 78
    goto/16 :goto_1

    .line 79
    .line 80
    :sswitch_1
    const-string v8, "H263-1998"

    .line 81
    .line 82
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-nez v6, :cond_2

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    const/16 v6, 0xf

    .line 90
    .line 91
    goto/16 :goto_1

    .line 92
    .line 93
    :sswitch_2
    const-string v8, "MP4V-ES"

    .line 94
    .line 95
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-nez v6, :cond_3

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    const/16 v6, 0xe

    .line 103
    .line 104
    goto/16 :goto_1

    .line 105
    .line 106
    :sswitch_3
    const-string v8, "AMR-WB"

    .line 107
    .line 108
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-nez v6, :cond_4

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_4
    const/16 v6, 0xd

    .line 116
    .line 117
    goto/16 :goto_1

    .line 118
    .line 119
    :sswitch_4
    invoke-virtual {v6, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-nez v6, :cond_5

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_5
    const/16 v6, 0xc

    .line 127
    .line 128
    goto/16 :goto_1

    .line 129
    .line 130
    :sswitch_5
    const-string v8, "PCMU"

    .line 131
    .line 132
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    if-nez v6, :cond_6

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_6
    const/16 v6, 0xb

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :sswitch_6
    const-string v8, "PCMA"

    .line 144
    .line 145
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-nez v6, :cond_7

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_7
    const/16 v6, 0xa

    .line 153
    .line 154
    goto/16 :goto_1

    .line 155
    .line 156
    :sswitch_7
    const-string v8, "OPUS"

    .line 157
    .line 158
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-nez v6, :cond_8

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_8
    move/from16 v6, v16

    .line 166
    .line 167
    goto/16 :goto_1

    .line 168
    .line 169
    :sswitch_8
    const-string v8, "H265"

    .line 170
    .line 171
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-nez v6, :cond_9

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_9
    move/from16 v6, v21

    .line 179
    .line 180
    goto/16 :goto_1

    .line 181
    .line 182
    :sswitch_9
    const-string v8, "H264"

    .line 183
    .line 184
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    if-nez v6, :cond_a

    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_a
    move/from16 v6, v17

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :sswitch_a
    const-string v8, "VP9"

    .line 195
    .line 196
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    if-nez v6, :cond_b

    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_b
    const/4 v6, 0x6

    .line 205
    goto :goto_1

    .line 206
    :sswitch_b
    const-string v8, "VP8"

    .line 207
    .line 208
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    if-nez v6, :cond_c

    .line 213
    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :cond_c
    move/from16 v6, v18

    .line 217
    .line 218
    goto :goto_1

    .line 219
    :sswitch_c
    invoke-virtual {v6, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    if-nez v6, :cond_d

    .line 224
    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :cond_d
    const/4 v6, 0x4

    .line 228
    goto :goto_1

    .line 229
    :sswitch_d
    const-string v8, "AMR"

    .line 230
    .line 231
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v6

    .line 235
    if-nez v6, :cond_e

    .line 236
    .line 237
    goto/16 :goto_0

    .line 238
    .line 239
    :cond_e
    const/4 v6, 0x3

    .line 240
    goto :goto_1

    .line 241
    :sswitch_e
    const-string v8, "AC3"

    .line 242
    .line 243
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    if-nez v6, :cond_f

    .line 248
    .line 249
    goto/16 :goto_0

    .line 250
    .line 251
    :cond_f
    const/4 v6, 0x2

    .line 252
    goto :goto_1

    .line 253
    :sswitch_f
    invoke-virtual {v6, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    if-nez v6, :cond_10

    .line 258
    .line 259
    goto/16 :goto_0

    .line 260
    .line 261
    :cond_10
    const/4 v6, 0x1

    .line 262
    goto :goto_1

    .line 263
    :sswitch_10
    const-string v8, "MPEG4-GENERIC"

    .line 264
    .line 265
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v6

    .line 269
    if-nez v6, :cond_11

    .line 270
    .line 271
    goto/16 :goto_0

    .line 272
    .line 273
    :cond_11
    const/4 v6, 0x0

    .line 274
    :goto_1
    const-string v8, "audio/mp4a-latm"

    .line 275
    .line 276
    const/16 v24, 0x1

    .line 277
    .line 278
    const-string v11, "audio/raw"

    .line 279
    .line 280
    const-string v9, "audio/3gpp"

    .line 281
    .line 282
    move/from16 v26, v6

    .line 283
    .line 284
    const-string v6, "video/x-vnd.on2.vp8"

    .line 285
    .line 286
    move/from16 v27, v10

    .line 287
    .line 288
    const-string v10, "video/x-vnd.on2.vp9"

    .line 289
    .line 290
    const-string v0, "video/avc"

    .line 291
    .line 292
    move-object/from16 v28, v4

    .line 293
    .line 294
    const-string v4, "video/hevc"

    .line 295
    .line 296
    const-string v1, "audio/opus"

    .line 297
    .line 298
    move-object/from16 v29, v15

    .line 299
    .line 300
    const-string v15, "audio/g711-alaw"

    .line 301
    .line 302
    move-object/from16 v30, v12

    .line 303
    .line 304
    const-string v12, "audio/g711-mlaw"

    .line 305
    .line 306
    move-object/from16 v31, v14

    .line 307
    .line 308
    const-string v14, "audio/amr-wb"

    .line 309
    .line 310
    move-object/from16 v32, v4

    .line 311
    .line 312
    const-string v4, "video/mp4v-es"

    .line 313
    .line 314
    move-object/from16 v33, v14

    .line 315
    .line 316
    const-string v14, "video/3gpp"

    .line 317
    .line 318
    move-object/from16 v34, v14

    .line 319
    .line 320
    const-string v14, "audio/ac3"

    .line 321
    .line 322
    packed-switch v26, :pswitch_data_0

    .line 323
    .line 324
    .line 325
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 326
    .line 327
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    throw v0

    .line 331
    :pswitch_0
    move-object/from16 v35, v13

    .line 332
    .line 333
    move-object/from16 v26, v34

    .line 334
    .line 335
    goto :goto_3

    .line 336
    :pswitch_1
    move-object/from16 v26, v4

    .line 337
    .line 338
    :goto_2
    move-object/from16 v35, v13

    .line 339
    .line 340
    goto :goto_3

    .line 341
    :pswitch_2
    move-object/from16 v35, v13

    .line 342
    .line 343
    move-object/from16 v26, v33

    .line 344
    .line 345
    goto :goto_3

    .line 346
    :pswitch_3
    move-object/from16 v26, v12

    .line 347
    .line 348
    goto :goto_2

    .line 349
    :pswitch_4
    move-object/from16 v35, v13

    .line 350
    .line 351
    move-object/from16 v26, v15

    .line 352
    .line 353
    goto :goto_3

    .line 354
    :pswitch_5
    move-object/from16 v26, v1

    .line 355
    .line 356
    goto :goto_2

    .line 357
    :pswitch_6
    move-object/from16 v35, v13

    .line 358
    .line 359
    move-object/from16 v26, v32

    .line 360
    .line 361
    goto :goto_3

    .line 362
    :pswitch_7
    move-object/from16 v26, v0

    .line 363
    .line 364
    goto :goto_2

    .line 365
    :pswitch_8
    move-object/from16 v26, v10

    .line 366
    .line 367
    goto :goto_2

    .line 368
    :pswitch_9
    move-object/from16 v26, v6

    .line 369
    .line 370
    goto :goto_2

    .line 371
    :pswitch_a
    move-object/from16 v26, v9

    .line 372
    .line 373
    goto :goto_2

    .line 374
    :pswitch_b
    move-object/from16 v35, v13

    .line 375
    .line 376
    move-object/from16 v26, v14

    .line 377
    .line 378
    goto :goto_3

    .line 379
    :pswitch_c
    move-object/from16 v26, v11

    .line 380
    .line 381
    goto :goto_2

    .line 382
    :pswitch_d
    move-object/from16 v26, v8

    .line 383
    .line 384
    goto :goto_2

    .line 385
    :goto_3
    invoke-static/range {v26 .. v26}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v13

    .line 389
    iput-object v13, v5, Lo/m;->m:Ljava/lang/String;

    .line 390
    .line 391
    iget v13, v7, LH/b;->c:I

    .line 392
    .line 393
    move-object/from16 v36, v8

    .line 394
    .line 395
    const-string v8, "audio"

    .line 396
    .line 397
    iget-object v2, v2, LH/c;->a:Ljava/lang/String;

    .line 398
    .line 399
    invoke-virtual {v8, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v2

    .line 403
    if-eqz v2, :cond_14

    .line 404
    .line 405
    iget v2, v7, LH/b;->d:I

    .line 406
    .line 407
    const/4 v7, -0x1

    .line 408
    if-eq v2, v7, :cond_12

    .line 409
    .line 410
    move-object/from16 v8, v26

    .line 411
    .line 412
    goto :goto_4

    .line 413
    :cond_12
    move-object/from16 v8, v26

    .line 414
    .line 415
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-eqz v2, :cond_13

    .line 420
    .line 421
    const/4 v2, 0x6

    .line 422
    goto :goto_4

    .line 423
    :cond_13
    move/from16 v2, v24

    .line 424
    .line 425
    :goto_4
    iput v13, v5, Lo/m;->C:I

    .line 426
    .line 427
    iput v2, v5, Lo/m;->B:I

    .line 428
    .line 429
    move v7, v2

    .line 430
    goto :goto_5

    .line 431
    :cond_14
    move-object/from16 v8, v26

    .line 432
    .line 433
    const/4 v7, -0x1

    .line 434
    :goto_5
    const-string v2, "fmtp"

    .line 435
    .line 436
    invoke-virtual {v3, v2}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    check-cast v2, Ljava/lang/String;

    .line 441
    .line 442
    if-nez v2, :cond_15

    .line 443
    .line 444
    sget-object v2, LS0/e0;->p:LS0/e0;

    .line 445
    .line 446
    move-object/from16 v26, v3

    .line 447
    .line 448
    move/from16 p2, v7

    .line 449
    .line 450
    move/from16 v37, v13

    .line 451
    .line 452
    goto :goto_8

    .line 453
    :cond_15
    sget v26, Lr/w;->a:I

    .line 454
    .line 455
    move-object/from16 v26, v3

    .line 456
    .line 457
    const-string v3, " "

    .line 458
    .line 459
    move/from16 v37, v13

    .line 460
    .line 461
    const/4 v13, 0x2

    .line 462
    invoke-virtual {v2, v3, v13}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    move/from16 p2, v7

    .line 467
    .line 468
    array-length v7, v3

    .line 469
    if-ne v7, v13, :cond_16

    .line 470
    .line 471
    move/from16 v7, v24

    .line 472
    .line 473
    goto :goto_6

    .line 474
    :cond_16
    const/4 v7, 0x0

    .line 475
    :goto_6
    invoke-static {v2, v7}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 476
    .line 477
    .line 478
    aget-object v2, v3, v24

    .line 479
    .line 480
    const-string v3, ";\\s?"

    .line 481
    .line 482
    const/4 v7, 0x0

    .line 483
    invoke-virtual {v2, v3, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    new-instance v3, LH/p;

    .line 488
    .line 489
    const/4 v13, 0x4

    .line 490
    invoke-direct {v3, v13}, LH/p;-><init>(I)V

    .line 491
    .line 492
    .line 493
    array-length v13, v2

    .line 494
    move/from16 v23, v7

    .line 495
    .line 496
    :goto_7
    if-ge v7, v13, :cond_17

    .line 497
    .line 498
    move-object/from16 v38, v2

    .line 499
    .line 500
    aget-object v2, v38, v7

    .line 501
    .line 502
    move/from16 v39, v7

    .line 503
    .line 504
    const-string v7, "="

    .line 505
    .line 506
    move/from16 v40, v13

    .line 507
    .line 508
    const/4 v13, 0x2

    .line 509
    invoke-virtual {v2, v7, v13}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    aget-object v7, v2, v23

    .line 514
    .line 515
    aget-object v2, v2, v24

    .line 516
    .line 517
    invoke-virtual {v3, v7, v2}, LH/p;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    add-int/lit8 v7, v39, 0x1

    .line 521
    .line 522
    move-object/from16 v2, v38

    .line 523
    .line 524
    move/from16 v13, v40

    .line 525
    .line 526
    const/16 v23, 0x0

    .line 527
    .line 528
    goto :goto_7

    .line 529
    :cond_17
    invoke-virtual {v3}, LH/p;->b()LS0/e0;

    .line 530
    .line 531
    .line 532
    move-result-object v2

    .line 533
    :goto_8
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    sparse-switch v3, :sswitch_data_1

    .line 538
    .line 539
    .line 540
    goto/16 :goto_9

    .line 541
    .line 542
    :sswitch_11
    invoke-virtual {v8, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 543
    .line 544
    .line 545
    move-result v0

    .line 546
    if-eqz v0, :cond_18

    .line 547
    .line 548
    const/16 v12, 0xd

    .line 549
    .line 550
    goto/16 :goto_a

    .line 551
    .line 552
    :sswitch_12
    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 553
    .line 554
    .line 555
    move-result v0

    .line 556
    if-eqz v0, :cond_18

    .line 557
    .line 558
    const/16 v12, 0xc

    .line 559
    .line 560
    goto/16 :goto_a

    .line 561
    .line 562
    :sswitch_13
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v0

    .line 566
    if-eqz v0, :cond_18

    .line 567
    .line 568
    move/from16 v12, v16

    .line 569
    .line 570
    goto/16 :goto_a

    .line 571
    .line 572
    :sswitch_14
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    if-eqz v0, :cond_18

    .line 577
    .line 578
    move/from16 v12, v21

    .line 579
    .line 580
    goto/16 :goto_a

    .line 581
    .line 582
    :sswitch_15
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v0

    .line 586
    if-eqz v0, :cond_18

    .line 587
    .line 588
    const/4 v12, 0x3

    .line 589
    goto :goto_a

    .line 590
    :sswitch_16
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 591
    .line 592
    .line 593
    move-result v0

    .line 594
    if-eqz v0, :cond_18

    .line 595
    .line 596
    move/from16 v12, v24

    .line 597
    .line 598
    goto :goto_a

    .line 599
    :sswitch_17
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    if-eqz v0, :cond_18

    .line 604
    .line 605
    const/4 v12, 0x6

    .line 606
    goto :goto_a

    .line 607
    :sswitch_18
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    if-eqz v0, :cond_18

    .line 612
    .line 613
    const/4 v12, 0x4

    .line 614
    goto :goto_a

    .line 615
    :sswitch_19
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    move-result v0

    .line 619
    if-eqz v0, :cond_18

    .line 620
    .line 621
    const/16 v12, 0xa

    .line 622
    .line 623
    goto :goto_a

    .line 624
    :sswitch_1a
    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    if-eqz v0, :cond_18

    .line 629
    .line 630
    const/16 v12, 0xb

    .line 631
    .line 632
    goto :goto_a

    .line 633
    :sswitch_1b
    move-object/from16 v0, v36

    .line 634
    .line 635
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 636
    .line 637
    .line 638
    move-result v0

    .line 639
    if-eqz v0, :cond_18

    .line 640
    .line 641
    const/4 v12, 0x0

    .line 642
    goto :goto_a

    .line 643
    :sswitch_1c
    move-object/from16 v0, v33

    .line 644
    .line 645
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 646
    .line 647
    .line 648
    move-result v0

    .line 649
    if-eqz v0, :cond_18

    .line 650
    .line 651
    const/4 v12, 0x2

    .line 652
    goto :goto_a

    .line 653
    :sswitch_1d
    move-object/from16 v0, v32

    .line 654
    .line 655
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    if-eqz v0, :cond_18

    .line 660
    .line 661
    move/from16 v12, v17

    .line 662
    .line 663
    goto :goto_a

    .line 664
    :sswitch_1e
    move-object/from16 v0, v34

    .line 665
    .line 666
    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 667
    .line 668
    .line 669
    move-result v0

    .line 670
    if-eqz v0, :cond_18

    .line 671
    .line 672
    move/from16 v12, v18

    .line 673
    .line 674
    goto :goto_a

    .line 675
    :cond_18
    :goto_9
    const/4 v12, -0x1

    .line 676
    :goto_a
    const-string v0, "config"

    .line 677
    .line 678
    const/16 v1, 0x120

    .line 679
    .line 680
    const/16 v3, 0x160

    .line 681
    .line 682
    const/16 v4, 0x140

    .line 683
    .line 684
    const-string v6, "profile-level-id"

    .line 685
    .line 686
    const-string v7, "missing attribute fmtp"

    .line 687
    .line 688
    const/16 v8, 0xf0

    .line 689
    .line 690
    packed-switch v12, :pswitch_data_1

    .line 691
    .line 692
    .line 693
    move/from16 v9, v24

    .line 694
    .line 695
    move-object/from16 v13, v35

    .line 696
    .line 697
    :goto_b
    move/from16 v11, v37

    .line 698
    .line 699
    :goto_c
    const/4 v7, 0x0

    .line 700
    goto/16 :goto_28

    .line 701
    .line 702
    :pswitch_e
    move-object/from16 v0, v31

    .line 703
    .line 704
    move-object/from16 v13, v35

    .line 705
    .line 706
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 707
    .line 708
    .line 709
    move-result v1

    .line 710
    if-nez v1, :cond_1a

    .line 711
    .line 712
    move-object/from16 v1, v30

    .line 713
    .line 714
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 715
    .line 716
    .line 717
    move-result v1

    .line 718
    if-eqz v1, :cond_19

    .line 719
    .line 720
    goto :goto_d

    .line 721
    :cond_19
    const/4 v1, 0x0

    .line 722
    goto :goto_e

    .line 723
    :cond_1a
    :goto_d
    move/from16 v1, v24

    .line 724
    .line 725
    :goto_e
    invoke-static {v1}, Lr/k;->c(Z)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    move-result v0

    .line 732
    if-eqz v0, :cond_1b

    .line 733
    .line 734
    const/4 v9, 0x3

    .line 735
    goto :goto_f

    .line 736
    :cond_1b
    const/high16 v9, 0x10000000

    .line 737
    .line 738
    :goto_f
    iput v9, v5, Lo/m;->D:I

    .line 739
    .line 740
    :goto_10
    move/from16 v9, v24

    .line 741
    .line 742
    goto :goto_b

    .line 743
    :pswitch_f
    move-object/from16 v13, v35

    .line 744
    .line 745
    iput v4, v5, Lo/m;->t:I

    .line 746
    .line 747
    iput v8, v5, Lo/m;->u:I

    .line 748
    .line 749
    goto :goto_10

    .line 750
    :pswitch_10
    move-object/from16 v13, v35

    .line 751
    .line 752
    iput v4, v5, Lo/m;->t:I

    .line 753
    .line 754
    iput v8, v5, Lo/m;->u:I

    .line 755
    .line 756
    goto :goto_10

    .line 757
    :pswitch_11
    move-object/from16 v13, v35

    .line 758
    .line 759
    invoke-virtual {v2}, LS0/e0;->isEmpty()Z

    .line 760
    .line 761
    .line 762
    move-result v0

    .line 763
    xor-int/lit8 v0, v0, 0x1

    .line 764
    .line 765
    invoke-static {v7, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 766
    .line 767
    .line 768
    const-string v0, "sprop-max-don-diff"

    .line 769
    .line 770
    invoke-virtual {v2, v0}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 771
    .line 772
    .line 773
    move-result v1

    .line 774
    if-eqz v1, :cond_1d

    .line 775
    .line 776
    invoke-virtual {v2, v0}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v0

    .line 780
    check-cast v0, Ljava/lang/String;

    .line 781
    .line 782
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 783
    .line 784
    .line 785
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 786
    .line 787
    .line 788
    move-result v0

    .line 789
    if-nez v0, :cond_1c

    .line 790
    .line 791
    move/from16 v1, v24

    .line 792
    .line 793
    goto :goto_11

    .line 794
    :cond_1c
    const/4 v1, 0x0

    .line 795
    :goto_11
    new-instance v3, Ljava/lang/StringBuilder;

    .line 796
    .line 797
    const-string v4, "non-zero sprop-max-don-diff "

    .line 798
    .line 799
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 800
    .line 801
    .line 802
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 803
    .line 804
    .line 805
    const-string v0, " is not supported"

    .line 806
    .line 807
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 808
    .line 809
    .line 810
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v0

    .line 814
    invoke-static {v0, v1}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 815
    .line 816
    .line 817
    :cond_1d
    const-string v0, "sprop-vps"

    .line 818
    .line 819
    invoke-virtual {v2, v0}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 820
    .line 821
    .line 822
    move-result v1

    .line 823
    const-string v3, "missing sprop-vps parameter"

    .line 824
    .line 825
    invoke-static {v3, v1}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v2, v0}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    check-cast v0, Ljava/lang/String;

    .line 833
    .line 834
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 835
    .line 836
    .line 837
    const-string v1, "sprop-sps"

    .line 838
    .line 839
    invoke-virtual {v2, v1}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 840
    .line 841
    .line 842
    move-result v3

    .line 843
    const-string v4, "missing sprop-sps parameter"

    .line 844
    .line 845
    invoke-static {v4, v3}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v2, v1}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 849
    .line 850
    .line 851
    move-result-object v1

    .line 852
    check-cast v1, Ljava/lang/String;

    .line 853
    .line 854
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 855
    .line 856
    .line 857
    const-string v3, "sprop-pps"

    .line 858
    .line 859
    invoke-virtual {v2, v3}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 860
    .line 861
    .line 862
    move-result v4

    .line 863
    const-string v6, "missing sprop-pps parameter"

    .line 864
    .line 865
    invoke-static {v6, v4}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 866
    .line 867
    .line 868
    invoke-virtual {v2, v3}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 869
    .line 870
    .line 871
    move-result-object v3

    .line 872
    check-cast v3, Ljava/lang/String;

    .line 873
    .line 874
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 875
    .line 876
    .line 877
    invoke-static {v0}, LH/z;->a(Ljava/lang/String;)[B

    .line 878
    .line 879
    .line 880
    move-result-object v0

    .line 881
    invoke-static {v1}, LH/z;->a(Ljava/lang/String;)[B

    .line 882
    .line 883
    .line 884
    move-result-object v1

    .line 885
    invoke-static {v3}, LH/z;->a(Ljava/lang/String;)[B

    .line 886
    .line 887
    .line 888
    move-result-object v3

    .line 889
    filled-new-array {v0, v1, v3}, [Ljava/lang/Object;

    .line 890
    .line 891
    .line 892
    move-result-object v0

    .line 893
    const/4 v1, 0x3

    .line 894
    invoke-static {v1, v0}, LS0/r;->b(I[Ljava/lang/Object;)V

    .line 895
    .line 896
    .line 897
    invoke-static {v1, v0}, LS0/I;->h(I[Ljava/lang/Object;)LS0/Z;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    iput-object v0, v5, Lo/m;->p:Ljava/util/List;

    .line 902
    .line 903
    move/from16 v1, v24

    .line 904
    .line 905
    invoke-virtual {v0, v1}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object v0

    .line 909
    check-cast v0, [B

    .line 910
    .line 911
    array-length v1, v0

    .line 912
    const/4 v3, 0x0

    .line 913
    const/4 v4, 0x4

    .line 914
    invoke-static {v0, v4, v1, v3}, Ls/o;->g([BIILL/T;)Ls/k;

    .line 915
    .line 916
    .line 917
    move-result-object v0

    .line 918
    iget v1, v0, Ls/k;->f:F

    .line 919
    .line 920
    iput v1, v5, Lo/m;->x:F

    .line 921
    .line 922
    iget v1, v0, Ls/k;->e:I

    .line 923
    .line 924
    iput v1, v5, Lo/m;->u:I

    .line 925
    .line 926
    iget v1, v0, Ls/k;->d:I

    .line 927
    .line 928
    iput v1, v5, Lo/m;->t:I

    .line 929
    .line 930
    iget v7, v0, Ls/k;->h:I

    .line 931
    .line 932
    iget v8, v0, Ls/k;->i:I

    .line 933
    .line 934
    iget v9, v0, Ls/k;->j:I

    .line 935
    .line 936
    iget v1, v0, Ls/k;->b:I

    .line 937
    .line 938
    add-int/lit8 v10, v1, 0x8

    .line 939
    .line 940
    iget v1, v0, Ls/k;->c:I

    .line 941
    .line 942
    add-int/lit8 v11, v1, 0x8

    .line 943
    .line 944
    new-instance v6, Lo/f;

    .line 945
    .line 946
    const/4 v12, 0x0

    .line 947
    invoke-direct/range {v6 .. v12}, Lo/f;-><init>(IIIII[B)V

    .line 948
    .line 949
    .line 950
    iput-object v6, v5, Lo/m;->A:Lo/f;

    .line 951
    .line 952
    iget-object v0, v0, Ls/k;->a:Ls/h;

    .line 953
    .line 954
    if-eqz v0, :cond_1e

    .line 955
    .line 956
    iget v6, v0, Ls/h;->a:I

    .line 957
    .line 958
    iget-boolean v7, v0, Ls/h;->b:Z

    .line 959
    .line 960
    iget v8, v0, Ls/h;->c:I

    .line 961
    .line 962
    iget v9, v0, Ls/h;->d:I

    .line 963
    .line 964
    iget-object v10, v0, Ls/h;->e:[I

    .line 965
    .line 966
    iget v11, v0, Ls/h;->f:I

    .line 967
    .line 968
    invoke-static/range {v6 .. v11}, Lr/a;->b(IZII[II)Ljava/lang/String;

    .line 969
    .line 970
    .line 971
    move-result-object v0

    .line 972
    iput-object v0, v5, Lo/m;->j:Ljava/lang/String;

    .line 973
    .line 974
    :cond_1e
    :goto_12
    move/from16 v11, v37

    .line 975
    .line 976
    :goto_13
    const/4 v7, 0x0

    .line 977
    const/4 v9, 0x1

    .line 978
    goto/16 :goto_28

    .line 979
    .line 980
    :pswitch_12
    move-object/from16 v13, v35

    .line 981
    .line 982
    invoke-virtual {v2}, LS0/e0;->isEmpty()Z

    .line 983
    .line 984
    .line 985
    move-result v0

    .line 986
    const/16 v24, 0x1

    .line 987
    .line 988
    xor-int/lit8 v0, v0, 0x1

    .line 989
    .line 990
    invoke-static {v7, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 991
    .line 992
    .line 993
    const-string v0, "sprop-parameter-sets"

    .line 994
    .line 995
    invoke-virtual {v2, v0}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 996
    .line 997
    .line 998
    move-result v1

    .line 999
    const-string v3, "missing sprop parameter"

    .line 1000
    .line 1001
    invoke-static {v3, v1}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual {v2, v0}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v0

    .line 1008
    check-cast v0, Ljava/lang/String;

    .line 1009
    .line 1010
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1011
    .line 1012
    .line 1013
    sget v1, Lr/w;->a:I

    .line 1014
    .line 1015
    const-string v1, ","

    .line 1016
    .line 1017
    const/4 v7, -0x1

    .line 1018
    invoke-virtual {v0, v1, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v0

    .line 1022
    array-length v1, v0

    .line 1023
    const/4 v3, 0x2

    .line 1024
    if-ne v1, v3, :cond_1f

    .line 1025
    .line 1026
    const/4 v1, 0x1

    .line 1027
    goto :goto_14

    .line 1028
    :cond_1f
    const/4 v1, 0x0

    .line 1029
    :goto_14
    const-string v3, "empty sprop value"

    .line 1030
    .line 1031
    invoke-static {v3, v1}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1032
    .line 1033
    .line 1034
    const/4 v7, 0x0

    .line 1035
    aget-object v1, v0, v7

    .line 1036
    .line 1037
    invoke-static {v1}, LH/z;->a(Ljava/lang/String;)[B

    .line 1038
    .line 1039
    .line 1040
    move-result-object v1

    .line 1041
    const/16 v24, 0x1

    .line 1042
    .line 1043
    aget-object v0, v0, v24

    .line 1044
    .line 1045
    invoke-static {v0}, LH/z;->a(Ljava/lang/String;)[B

    .line 1046
    .line 1047
    .line 1048
    move-result-object v0

    .line 1049
    invoke-static {v1, v0}, LS0/I;->o(Ljava/lang/Object;Ljava/lang/Object;)LS0/Z;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v0

    .line 1053
    iput-object v0, v5, Lo/m;->p:Ljava/util/List;

    .line 1054
    .line 1055
    invoke-virtual {v0, v7}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v0

    .line 1059
    check-cast v0, [B

    .line 1060
    .line 1061
    array-length v1, v0

    .line 1062
    const/4 v4, 0x4

    .line 1063
    invoke-static {v0, v4, v1}, Ls/o;->i([BII)Ls/n;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v0

    .line 1067
    iget v1, v0, Ls/n;->g:F

    .line 1068
    .line 1069
    iput v1, v5, Lo/m;->x:F

    .line 1070
    .line 1071
    iget v1, v0, Ls/n;->f:I

    .line 1072
    .line 1073
    iput v1, v5, Lo/m;->u:I

    .line 1074
    .line 1075
    iget v1, v0, Ls/n;->e:I

    .line 1076
    .line 1077
    iput v1, v5, Lo/m;->t:I

    .line 1078
    .line 1079
    iget v15, v0, Ls/n;->p:I

    .line 1080
    .line 1081
    iget v1, v0, Ls/n;->q:I

    .line 1082
    .line 1083
    iget v3, v0, Ls/n;->r:I

    .line 1084
    .line 1085
    iget v4, v0, Ls/n;->h:I

    .line 1086
    .line 1087
    add-int/lit8 v18, v4, 0x8

    .line 1088
    .line 1089
    iget v4, v0, Ls/n;->i:I

    .line 1090
    .line 1091
    add-int/lit8 v19, v4, 0x8

    .line 1092
    .line 1093
    new-instance v14, Lo/f;

    .line 1094
    .line 1095
    const/16 v20, 0x0

    .line 1096
    .line 1097
    move/from16 v16, v1

    .line 1098
    .line 1099
    move/from16 v17, v3

    .line 1100
    .line 1101
    invoke-direct/range {v14 .. v20}, Lo/f;-><init>(IIIII[B)V

    .line 1102
    .line 1103
    .line 1104
    iput-object v14, v5, Lo/m;->A:Lo/f;

    .line 1105
    .line 1106
    invoke-virtual {v2, v6}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v1

    .line 1110
    check-cast v1, Ljava/lang/String;

    .line 1111
    .line 1112
    if-eqz v1, :cond_20

    .line 1113
    .line 1114
    const-string v0, "avc1."

    .line 1115
    .line 1116
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v0

    .line 1120
    iput-object v0, v5, Lo/m;->j:Ljava/lang/String;

    .line 1121
    .line 1122
    goto/16 :goto_12

    .line 1123
    .line 1124
    :cond_20
    iget v1, v0, Ls/n;->a:I

    .line 1125
    .line 1126
    iget v3, v0, Ls/n;->b:I

    .line 1127
    .line 1128
    iget v0, v0, Ls/n;->c:I

    .line 1129
    .line 1130
    invoke-static {v1, v3, v0}, Lr/a;->a(III)Ljava/lang/String;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v0

    .line 1134
    iput-object v0, v5, Lo/m;->j:Ljava/lang/String;

    .line 1135
    .line 1136
    goto/16 :goto_12

    .line 1137
    .line 1138
    :pswitch_13
    move-object/from16 v13, v35

    .line 1139
    .line 1140
    iput v3, v5, Lo/m;->t:I

    .line 1141
    .line 1142
    iput v1, v5, Lo/m;->u:I

    .line 1143
    .line 1144
    goto/16 :goto_12

    .line 1145
    .line 1146
    :pswitch_14
    move-object/from16 v13, v35

    .line 1147
    .line 1148
    invoke-virtual {v2}, LS0/e0;->isEmpty()Z

    .line 1149
    .line 1150
    .line 1151
    move-result v4

    .line 1152
    const/16 v24, 0x1

    .line 1153
    .line 1154
    xor-int/lit8 v4, v4, 0x1

    .line 1155
    .line 1156
    invoke-static {v4}, Lr/k;->c(Z)V

    .line 1157
    .line 1158
    .line 1159
    invoke-virtual {v2, v0}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v0

    .line 1163
    check-cast v0, Ljava/lang/String;

    .line 1164
    .line 1165
    if-eqz v0, :cond_2b

    .line 1166
    .line 1167
    invoke-static {v0}, Lr/w;->r(Ljava/lang/String;)[B

    .line 1168
    .line 1169
    .line 1170
    move-result-object v0

    .line 1171
    invoke-static {v0}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v1

    .line 1175
    iput-object v1, v5, Lo/m;->p:Ljava/util/List;

    .line 1176
    .line 1177
    sget-object v1, Lr/a;->a:[B

    .line 1178
    .line 1179
    new-instance v1, Lr/o;

    .line 1180
    .line 1181
    invoke-direct {v1, v0}, Lr/o;-><init>([B)V

    .line 1182
    .line 1183
    .line 1184
    const/4 v7, 0x0

    .line 1185
    :goto_15
    add-int/lit8 v3, v7, 0x3

    .line 1186
    .line 1187
    array-length v4, v0

    .line 1188
    if-ge v3, v4, :cond_23

    .line 1189
    .line 1190
    invoke-virtual {v1}, Lr/o;->x()I

    .line 1191
    .line 1192
    .line 1193
    move-result v4

    .line 1194
    const/4 v9, 0x1

    .line 1195
    if-ne v4, v9, :cond_22

    .line 1196
    .line 1197
    aget-byte v3, v0, v3

    .line 1198
    .line 1199
    and-int/2addr v3, v8

    .line 1200
    const/16 v4, 0x20

    .line 1201
    .line 1202
    if-eq v3, v4, :cond_21

    .line 1203
    .line 1204
    goto :goto_16

    .line 1205
    :cond_21
    const/4 v1, 0x1

    .line 1206
    goto :goto_17

    .line 1207
    :cond_22
    :goto_16
    iget v3, v1, Lr/o;->b:I

    .line 1208
    .line 1209
    const/16 v22, 0x2

    .line 1210
    .line 1211
    add-int/lit8 v3, v3, -0x2

    .line 1212
    .line 1213
    invoke-virtual {v1, v3}, Lr/o;->G(I)V

    .line 1214
    .line 1215
    .line 1216
    add-int/lit8 v7, v7, 0x1

    .line 1217
    .line 1218
    goto :goto_15

    .line 1219
    :cond_23
    const/4 v1, 0x0

    .line 1220
    :goto_17
    const-string v3, "Invalid input: VOL not found."

    .line 1221
    .line 1222
    invoke-static {v3, v1}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1223
    .line 1224
    .line 1225
    new-instance v1, LT/K;

    .line 1226
    .line 1227
    array-length v3, v0

    .line 1228
    invoke-direct {v1, v0, v3}, LT/K;-><init>([BI)V

    .line 1229
    .line 1230
    .line 1231
    const/4 v4, 0x4

    .line 1232
    add-int/2addr v7, v4

    .line 1233
    mul-int/lit8 v7, v7, 0x8

    .line 1234
    .line 1235
    invoke-virtual {v1, v7}, LT/K;->t(I)V

    .line 1236
    .line 1237
    .line 1238
    const/4 v9, 0x1

    .line 1239
    invoke-virtual {v1, v9}, LT/K;->t(I)V

    .line 1240
    .line 1241
    .line 1242
    move/from16 v0, v21

    .line 1243
    .line 1244
    invoke-virtual {v1, v0}, LT/K;->t(I)V

    .line 1245
    .line 1246
    .line 1247
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1248
    .line 1249
    .line 1250
    move-result v3

    .line 1251
    if-eqz v3, :cond_24

    .line 1252
    .line 1253
    invoke-virtual {v1, v4}, LT/K;->t(I)V

    .line 1254
    .line 1255
    .line 1256
    const/4 v3, 0x3

    .line 1257
    invoke-virtual {v1, v3}, LT/K;->t(I)V

    .line 1258
    .line 1259
    .line 1260
    :cond_24
    invoke-virtual {v1, v4}, LT/K;->i(I)I

    .line 1261
    .line 1262
    .line 1263
    move-result v3

    .line 1264
    const/16 v4, 0xf

    .line 1265
    .line 1266
    if-ne v3, v4, :cond_25

    .line 1267
    .line 1268
    invoke-virtual {v1, v0}, LT/K;->t(I)V

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v1, v0}, LT/K;->t(I)V

    .line 1272
    .line 1273
    .line 1274
    :cond_25
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1275
    .line 1276
    .line 1277
    move-result v0

    .line 1278
    const/4 v3, 0x2

    .line 1279
    if-eqz v0, :cond_26

    .line 1280
    .line 1281
    invoke-virtual {v1, v3}, LT/K;->t(I)V

    .line 1282
    .line 1283
    .line 1284
    const/4 v9, 0x1

    .line 1285
    invoke-virtual {v1, v9}, LT/K;->t(I)V

    .line 1286
    .line 1287
    .line 1288
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1289
    .line 1290
    .line 1291
    move-result v0

    .line 1292
    if-eqz v0, :cond_26

    .line 1293
    .line 1294
    const/16 v0, 0x4f

    .line 1295
    .line 1296
    invoke-virtual {v1, v0}, LT/K;->t(I)V

    .line 1297
    .line 1298
    .line 1299
    :cond_26
    invoke-virtual {v1, v3}, LT/K;->i(I)I

    .line 1300
    .line 1301
    .line 1302
    move-result v0

    .line 1303
    if-nez v0, :cond_27

    .line 1304
    .line 1305
    const/4 v0, 0x1

    .line 1306
    goto :goto_18

    .line 1307
    :cond_27
    const/4 v0, 0x0

    .line 1308
    :goto_18
    const-string v3, "Only supports rectangular video object layer shape."

    .line 1309
    .line 1310
    invoke-static {v3, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1311
    .line 1312
    .line 1313
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1314
    .line 1315
    .line 1316
    move-result v0

    .line 1317
    invoke-static {v0}, Lr/k;->c(Z)V

    .line 1318
    .line 1319
    .line 1320
    const/16 v0, 0x10

    .line 1321
    .line 1322
    invoke-virtual {v1, v0}, LT/K;->i(I)I

    .line 1323
    .line 1324
    .line 1325
    move-result v0

    .line 1326
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1327
    .line 1328
    .line 1329
    move-result v3

    .line 1330
    invoke-static {v3}, Lr/k;->c(Z)V

    .line 1331
    .line 1332
    .line 1333
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1334
    .line 1335
    .line 1336
    move-result v3

    .line 1337
    if-eqz v3, :cond_2a

    .line 1338
    .line 1339
    if-lez v0, :cond_28

    .line 1340
    .line 1341
    const/4 v3, 0x1

    .line 1342
    goto :goto_19

    .line 1343
    :cond_28
    const/4 v3, 0x0

    .line 1344
    :goto_19
    invoke-static {v3}, Lr/k;->c(Z)V

    .line 1345
    .line 1346
    .line 1347
    const/16 v25, -0x1

    .line 1348
    .line 1349
    add-int/lit8 v0, v0, -0x1

    .line 1350
    .line 1351
    const/4 v7, 0x0

    .line 1352
    :goto_1a
    if-lez v0, :cond_29

    .line 1353
    .line 1354
    add-int/lit8 v7, v7, 0x1

    .line 1355
    .line 1356
    shr-int/lit8 v0, v0, 0x1

    .line 1357
    .line 1358
    goto :goto_1a

    .line 1359
    :cond_29
    invoke-virtual {v1, v7}, LT/K;->t(I)V

    .line 1360
    .line 1361
    .line 1362
    :cond_2a
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1363
    .line 1364
    .line 1365
    move-result v0

    .line 1366
    invoke-static {v0}, Lr/k;->c(Z)V

    .line 1367
    .line 1368
    .line 1369
    const/16 v0, 0xd

    .line 1370
    .line 1371
    invoke-virtual {v1, v0}, LT/K;->i(I)I

    .line 1372
    .line 1373
    .line 1374
    move-result v3

    .line 1375
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1376
    .line 1377
    .line 1378
    move-result v4

    .line 1379
    invoke-static {v4}, Lr/k;->c(Z)V

    .line 1380
    .line 1381
    .line 1382
    invoke-virtual {v1, v0}, LT/K;->i(I)I

    .line 1383
    .line 1384
    .line 1385
    move-result v0

    .line 1386
    invoke-virtual {v1}, LT/K;->h()Z

    .line 1387
    .line 1388
    .line 1389
    move-result v4

    .line 1390
    invoke-static {v4}, Lr/k;->c(Z)V

    .line 1391
    .line 1392
    .line 1393
    const/4 v9, 0x1

    .line 1394
    invoke-virtual {v1, v9}, LT/K;->t(I)V

    .line 1395
    .line 1396
    .line 1397
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1398
    .line 1399
    .line 1400
    move-result-object v1

    .line 1401
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v0

    .line 1405
    invoke-static {v1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v0

    .line 1409
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1410
    .line 1411
    check-cast v1, Ljava/lang/Integer;

    .line 1412
    .line 1413
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 1414
    .line 1415
    .line 1416
    move-result v1

    .line 1417
    iput v1, v5, Lo/m;->t:I

    .line 1418
    .line 1419
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1420
    .line 1421
    check-cast v0, Ljava/lang/Integer;

    .line 1422
    .line 1423
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1424
    .line 1425
    .line 1426
    move-result v0

    .line 1427
    iput v0, v5, Lo/m;->u:I

    .line 1428
    .line 1429
    goto :goto_1b

    .line 1430
    :cond_2b
    iput v3, v5, Lo/m;->t:I

    .line 1431
    .line 1432
    iput v1, v5, Lo/m;->u:I

    .line 1433
    .line 1434
    :goto_1b
    invoke-virtual {v2, v6}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1435
    .line 1436
    .line 1437
    move-result-object v0

    .line 1438
    check-cast v0, Ljava/lang/String;

    .line 1439
    .line 1440
    if-nez v0, :cond_2c

    .line 1441
    .line 1442
    const-string v0, "1"

    .line 1443
    .line 1444
    :cond_2c
    const-string v1, "mp4v."

    .line 1445
    .line 1446
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v0

    .line 1450
    iput-object v0, v5, Lo/m;->j:Ljava/lang/String;

    .line 1451
    .line 1452
    goto/16 :goto_12

    .line 1453
    .line 1454
    :pswitch_15
    move/from16 v1, p2

    .line 1455
    .line 1456
    move-object/from16 v13, v35

    .line 1457
    .line 1458
    const/4 v7, -0x1

    .line 1459
    if-eq v1, v7, :cond_2d

    .line 1460
    .line 1461
    const/4 v0, 0x1

    .line 1462
    goto :goto_1c

    .line 1463
    :cond_2d
    const/4 v0, 0x0

    .line 1464
    :goto_1c
    invoke-static {v0}, Lr/k;->c(Z)V

    .line 1465
    .line 1466
    .line 1467
    const v0, 0xbb80

    .line 1468
    .line 1469
    .line 1470
    move/from16 v11, v37

    .line 1471
    .line 1472
    if-ne v11, v0, :cond_2e

    .line 1473
    .line 1474
    const/4 v0, 0x1

    .line 1475
    goto :goto_1d

    .line 1476
    :cond_2e
    const/4 v0, 0x0

    .line 1477
    :goto_1d
    const-string v1, "Invalid OPUS clock rate."

    .line 1478
    .line 1479
    invoke-static {v1, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1480
    .line 1481
    .line 1482
    goto/16 :goto_13

    .line 1483
    .line 1484
    :pswitch_16
    move/from16 v1, p2

    .line 1485
    .line 1486
    move/from16 v9, v24

    .line 1487
    .line 1488
    move-object/from16 v13, v35

    .line 1489
    .line 1490
    move/from16 v11, v37

    .line 1491
    .line 1492
    if-ne v1, v9, :cond_2f

    .line 1493
    .line 1494
    move v0, v9

    .line 1495
    goto :goto_1e

    .line 1496
    :cond_2f
    const/4 v0, 0x0

    .line 1497
    :goto_1e
    const-string v1, "Multi channel AMR is not currently supported."

    .line 1498
    .line 1499
    invoke-static {v1, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1500
    .line 1501
    .line 1502
    invoke-virtual {v2}, LS0/e0;->isEmpty()Z

    .line 1503
    .line 1504
    .line 1505
    move-result v0

    .line 1506
    xor-int/2addr v0, v9

    .line 1507
    const-string v1, "fmtp parameters must include octet-align."

    .line 1508
    .line 1509
    invoke-static {v1, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1510
    .line 1511
    .line 1512
    const-string v0, "octet-align"

    .line 1513
    .line 1514
    invoke-virtual {v2, v0}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 1515
    .line 1516
    .line 1517
    move-result v0

    .line 1518
    const-string v1, "Only octet aligned mode is currently supported."

    .line 1519
    .line 1520
    invoke-static {v1, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1521
    .line 1522
    .line 1523
    const-string v0, "interleaving"

    .line 1524
    .line 1525
    invoke-virtual {v2, v0}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 1526
    .line 1527
    .line 1528
    move-result v0

    .line 1529
    xor-int/2addr v0, v9

    .line 1530
    const-string v1, "Interleaving mode is not currently supported."

    .line 1531
    .line 1532
    invoke-static {v1, v0}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1533
    .line 1534
    .line 1535
    goto/16 :goto_c

    .line 1536
    .line 1537
    :pswitch_17
    move/from16 v1, p2

    .line 1538
    .line 1539
    move/from16 v9, v24

    .line 1540
    .line 1541
    move-object/from16 v13, v35

    .line 1542
    .line 1543
    move/from16 v11, v37

    .line 1544
    .line 1545
    const/4 v3, -0x1

    .line 1546
    if-eq v1, v3, :cond_30

    .line 1547
    .line 1548
    move/from16 v24, v9

    .line 1549
    .line 1550
    goto :goto_1f

    .line 1551
    :cond_30
    const/16 v24, 0x0

    .line 1552
    .line 1553
    :goto_1f
    invoke-static/range {v24 .. v24}, Lr/k;->c(Z)V

    .line 1554
    .line 1555
    .line 1556
    invoke-virtual {v2}, LS0/e0;->isEmpty()Z

    .line 1557
    .line 1558
    .line 1559
    move-result v3

    .line 1560
    xor-int/2addr v3, v9

    .line 1561
    invoke-static {v7, v3}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1562
    .line 1563
    .line 1564
    move-object/from16 v3, v29

    .line 1565
    .line 1566
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1567
    .line 1568
    .line 1569
    move-result v4

    .line 1570
    if-eqz v4, :cond_38

    .line 1571
    .line 1572
    const-string v4, "cpresent"

    .line 1573
    .line 1574
    invoke-virtual {v2, v4}, LS0/e0;->containsKey(Ljava/lang/Object;)Z

    .line 1575
    .line 1576
    .line 1577
    move-result v7

    .line 1578
    if-eqz v7, :cond_31

    .line 1579
    .line 1580
    invoke-virtual {v2, v4}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v4

    .line 1584
    check-cast v4, Ljava/lang/String;

    .line 1585
    .line 1586
    const-string v7, "0"

    .line 1587
    .line 1588
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1589
    .line 1590
    .line 1591
    move-result v4

    .line 1592
    if-eqz v4, :cond_31

    .line 1593
    .line 1594
    const/4 v7, 0x1

    .line 1595
    goto :goto_20

    .line 1596
    :cond_31
    const/4 v7, 0x0

    .line 1597
    :goto_20
    const-string v4, "Only supports cpresent=0 in AAC audio."

    .line 1598
    .line 1599
    invoke-static {v4, v7}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1600
    .line 1601
    .line 1602
    invoke-virtual {v2, v0}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v0

    .line 1606
    check-cast v0, Ljava/lang/String;

    .line 1607
    .line 1608
    if-eqz v0, :cond_37

    .line 1609
    .line 1610
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1611
    .line 1612
    .line 1613
    move-result v4

    .line 1614
    const/16 v22, 0x2

    .line 1615
    .line 1616
    rem-int/lit8 v4, v4, 0x2

    .line 1617
    .line 1618
    if-nez v4, :cond_32

    .line 1619
    .line 1620
    const/4 v7, 0x1

    .line 1621
    goto :goto_21

    .line 1622
    :cond_32
    const/4 v7, 0x0

    .line 1623
    :goto_21
    const-string v4, "Malformat MPEG4 config: "

    .line 1624
    .line 1625
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1626
    .line 1627
    .line 1628
    move-result-object v4

    .line 1629
    invoke-static {v4, v7}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1630
    .line 1631
    .line 1632
    new-instance v4, LT/K;

    .line 1633
    .line 1634
    invoke-static {v0}, Lr/w;->r(Ljava/lang/String;)[B

    .line 1635
    .line 1636
    .line 1637
    move-result-object v0

    .line 1638
    array-length v7, v0

    .line 1639
    invoke-direct {v4, v0, v7}, LT/K;-><init>([BI)V

    .line 1640
    .line 1641
    .line 1642
    const/4 v9, 0x1

    .line 1643
    invoke-virtual {v4, v9}, LT/K;->i(I)I

    .line 1644
    .line 1645
    .line 1646
    move-result v0

    .line 1647
    if-nez v0, :cond_33

    .line 1648
    .line 1649
    move v7, v9

    .line 1650
    goto :goto_22

    .line 1651
    :cond_33
    const/4 v7, 0x0

    .line 1652
    :goto_22
    const-string v0, "Only supports audio mux version 0."

    .line 1653
    .line 1654
    invoke-static {v0, v7}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1655
    .line 1656
    .line 1657
    invoke-virtual {v4, v9}, LT/K;->i(I)I

    .line 1658
    .line 1659
    .line 1660
    move-result v0

    .line 1661
    if-ne v0, v9, :cond_34

    .line 1662
    .line 1663
    move v7, v9

    .line 1664
    goto :goto_23

    .line 1665
    :cond_34
    const/4 v7, 0x0

    .line 1666
    :goto_23
    const-string v0, "Only supports allStreamsSameTimeFraming."

    .line 1667
    .line 1668
    invoke-static {v0, v7}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1669
    .line 1670
    .line 1671
    const/4 v0, 0x6

    .line 1672
    invoke-virtual {v4, v0}, LT/K;->t(I)V

    .line 1673
    .line 1674
    .line 1675
    const/4 v0, 0x4

    .line 1676
    invoke-virtual {v4, v0}, LT/K;->i(I)I

    .line 1677
    .line 1678
    .line 1679
    move-result v0

    .line 1680
    if-nez v0, :cond_35

    .line 1681
    .line 1682
    move v7, v9

    .line 1683
    goto :goto_24

    .line 1684
    :cond_35
    const/4 v7, 0x0

    .line 1685
    :goto_24
    const-string v0, "Only supports one program."

    .line 1686
    .line 1687
    invoke-static {v0, v7}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1688
    .line 1689
    .line 1690
    const/4 v0, 0x3

    .line 1691
    invoke-virtual {v4, v0}, LT/K;->i(I)I

    .line 1692
    .line 1693
    .line 1694
    move-result v0

    .line 1695
    if-nez v0, :cond_36

    .line 1696
    .line 1697
    move v7, v9

    .line 1698
    goto :goto_25

    .line 1699
    :cond_36
    const/4 v7, 0x0

    .line 1700
    :goto_25
    const-string v0, "Only supports one numLayer."

    .line 1701
    .line 1702
    invoke-static {v0, v7}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1703
    .line 1704
    .line 1705
    const/4 v7, 0x0

    .line 1706
    :try_start_0
    invoke-static {v4, v7}, LT/b;->p(LT/K;Z)LT/a;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v0
    :try_end_0
    .catch Lo/D; {:try_start_0 .. :try_end_0} :catch_0

    .line 1710
    iget v4, v0, LT/a;->b:I

    .line 1711
    .line 1712
    iput v4, v5, Lo/m;->C:I

    .line 1713
    .line 1714
    iget v4, v0, LT/a;->c:I

    .line 1715
    .line 1716
    iput v4, v5, Lo/m;->B:I

    .line 1717
    .line 1718
    iget-object v0, v0, LT/a;->a:Ljava/lang/String;

    .line 1719
    .line 1720
    iput-object v0, v5, Lo/m;->j:Ljava/lang/String;

    .line 1721
    .line 1722
    goto :goto_26

    .line 1723
    :catch_0
    move-exception v0

    .line 1724
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1725
    .line 1726
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 1727
    .line 1728
    .line 1729
    throw v1

    .line 1730
    :cond_37
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1731
    .line 1732
    const-string v1, "AAC audio stream must include config fmtp parameter"

    .line 1733
    .line 1734
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1735
    .line 1736
    .line 1737
    throw v0

    .line 1738
    :cond_38
    const/4 v7, 0x0

    .line 1739
    const/4 v9, 0x1

    .line 1740
    :goto_26
    invoke-virtual {v2, v6}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1741
    .line 1742
    .line 1743
    move-result-object v0

    .line 1744
    check-cast v0, Ljava/lang/String;

    .line 1745
    .line 1746
    if-nez v0, :cond_39

    .line 1747
    .line 1748
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1749
    .line 1750
    .line 1751
    move-result v3

    .line 1752
    if-eqz v3, :cond_39

    .line 1753
    .line 1754
    const-string v0, "30"

    .line 1755
    .line 1756
    :cond_39
    if-eqz v0, :cond_3a

    .line 1757
    .line 1758
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 1759
    .line 1760
    .line 1761
    move-result v3

    .line 1762
    if-nez v3, :cond_3a

    .line 1763
    .line 1764
    move v3, v9

    .line 1765
    goto :goto_27

    .line 1766
    :cond_3a
    move v3, v7

    .line 1767
    :goto_27
    const-string v4, "missing profile-level-id param"

    .line 1768
    .line 1769
    invoke-static {v4, v3}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 1770
    .line 1771
    .line 1772
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1773
    .line 1774
    const-string v4, "mp4a.40."

    .line 1775
    .line 1776
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1777
    .line 1778
    .line 1779
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1780
    .line 1781
    .line 1782
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1783
    .line 1784
    .line 1785
    move-result-object v0

    .line 1786
    iput-object v0, v5, Lo/m;->j:Ljava/lang/String;

    .line 1787
    .line 1788
    invoke-static {v11, v1}, LT/b;->a(II)[B

    .line 1789
    .line 1790
    .line 1791
    move-result-object v0

    .line 1792
    invoke-static {v0}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 1793
    .line 1794
    .line 1795
    move-result-object v0

    .line 1796
    iput-object v0, v5, Lo/m;->p:Ljava/util/List;

    .line 1797
    .line 1798
    :goto_28
    if-lez v11, :cond_3b

    .line 1799
    .line 1800
    move v7, v9

    .line 1801
    :cond_3b
    invoke-static {v7}, Lr/k;->c(Z)V

    .line 1802
    .line 1803
    .line 1804
    new-instance v8, LH/n;

    .line 1805
    .line 1806
    new-instance v9, Lo/n;

    .line 1807
    .line 1808
    invoke-direct {v9, v5}, Lo/n;-><init>(Lo/m;)V

    .line 1809
    .line 1810
    .line 1811
    move-object v12, v2

    .line 1812
    move/from16 v10, v27

    .line 1813
    .line 1814
    invoke-direct/range {v8 .. v13}, LH/n;-><init>(Lo/n;IILS0/e0;Ljava/lang/String;)V

    .line 1815
    .line 1816
    .line 1817
    move-object/from16 v1, p0

    .line 1818
    .line 1819
    iput-object v8, v1, LH/z;->a:LH/n;

    .line 1820
    .line 1821
    move-object/from16 v0, v26

    .line 1822
    .line 1823
    move-object/from16 v2, v28

    .line 1824
    .line 1825
    invoke-virtual {v0, v2}, LS0/e0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1826
    .line 1827
    .line 1828
    move-result-object v0

    .line 1829
    check-cast v0, Ljava/lang/String;

    .line 1830
    .line 1831
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1832
    .line 1833
    .line 1834
    move-result-object v2

    .line 1835
    invoke-virtual {v2}, Landroid/net/Uri;->isAbsolute()Z

    .line 1836
    .line 1837
    .line 1838
    move-result v3

    .line 1839
    if-eqz v3, :cond_3c

    .line 1840
    .line 1841
    goto :goto_2a

    .line 1842
    :cond_3c
    const-string v2, "Content-Base"

    .line 1843
    .line 1844
    move-object/from16 v3, p1

    .line 1845
    .line 1846
    invoke-virtual {v3, v2}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1847
    .line 1848
    .line 1849
    move-result-object v4

    .line 1850
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1851
    .line 1852
    .line 1853
    move-result v4

    .line 1854
    if-nez v4, :cond_3d

    .line 1855
    .line 1856
    invoke-virtual {v3, v2}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1857
    .line 1858
    .line 1859
    move-result-object v2

    .line 1860
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1861
    .line 1862
    .line 1863
    move-result-object v2

    .line 1864
    goto :goto_29

    .line 1865
    :cond_3d
    const-string v2, "Content-Location"

    .line 1866
    .line 1867
    invoke-virtual {v3, v2}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1868
    .line 1869
    .line 1870
    move-result-object v4

    .line 1871
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1872
    .line 1873
    .line 1874
    move-result v4

    .line 1875
    if-nez v4, :cond_3e

    .line 1876
    .line 1877
    invoke-virtual {v3, v2}, LH/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v2

    .line 1881
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1882
    .line 1883
    .line 1884
    move-result-object v2

    .line 1885
    goto :goto_29

    .line 1886
    :cond_3e
    move-object/from16 v2, p3

    .line 1887
    .line 1888
    :goto_29
    const-string v3, "*"

    .line 1889
    .line 1890
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1891
    .line 1892
    .line 1893
    move-result v3

    .line 1894
    if-eqz v3, :cond_3f

    .line 1895
    .line 1896
    goto :goto_2a

    .line 1897
    :cond_3f
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 1898
    .line 1899
    .line 1900
    move-result-object v2

    .line 1901
    invoke-virtual {v2, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 1902
    .line 1903
    .line 1904
    move-result-object v0

    .line 1905
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 1906
    .line 1907
    .line 1908
    move-result-object v2

    .line 1909
    :goto_2a
    iput-object v2, v1, LH/z;->b:Landroid/net/Uri;

    .line 1910
    .line 1911
    return-void

    .line 1912
    nop

    .line 1913
    :sswitch_data_0
    .sparse-switch
        -0x7290cac7 -> :sswitch_10
        0x96c -> :sswitch_f
        0xfc51 -> :sswitch_e
        0xfda6 -> :sswitch_d
        0x12371 -> :sswitch_c
        0x14cbe -> :sswitch_b
        0x14cbf -> :sswitch_a
        0x217d28 -> :sswitch_9
        0x217d29 -> :sswitch_8
        0x25203f -> :sswitch_7
        0x2562c7 -> :sswitch_6
        0x2562db -> :sswitch_5
        0x3f401eeb -> :sswitch_4
        0x734e0c52 -> :sswitch_3
        0x74c813f6 -> :sswitch_2
        0x7f62e82d -> :sswitch_1
        0x7f6339a4 -> :sswitch_0
    .end sparse-switch

    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_c
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_d
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    :sswitch_data_1
    .sparse-switch
        -0x63306f58 -> :sswitch_1e
        -0x63185e82 -> :sswitch_1d
        -0x5fc6f775 -> :sswitch_1c
        -0x3313c2e -> :sswitch_1b
        0xb269698 -> :sswitch_1a
        0xb26d66f -> :sswitch_19
        0x46cdc642 -> :sswitch_18
        0x4f62373a -> :sswitch_17
        0x59976a2d -> :sswitch_16
        0x59b2d2d8 -> :sswitch_15
        0x5f50bed8 -> :sswitch_14
        0x5f50bed9 -> :sswitch_13
        0x71710385 -> :sswitch_12
        0x717677f9 -> :sswitch_11
    .end sparse-switch

    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch
.end method

.method public static a(Ljava/lang/String;)[B
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x4

    .line 8
    add-int/2addr v1, v2

    .line 9
    new-array v1, v1, [B

    .line 10
    .line 11
    sget-object v3, Ls/o;->a:[B

    .line 12
    .line 13
    invoke-static {v3, v0, v1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    .line 15
    .line 16
    array-length v3, p0

    .line 17
    invoke-static {p0, v0, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const-class v2, LH/z;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    if-eq v2, v3, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, LH/z;

    .line 18
    .line 19
    iget-object v2, p0, LH/z;->a:LH/n;

    .line 20
    .line 21
    iget-object v3, p1, LH/z;->a:LH/n;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, LH/n;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget-object v2, p0, LH/z;->b:Landroid/net/Uri;

    .line 30
    .line 31
    iget-object p1, p1, LH/z;->b:Landroid/net/Uri;

    .line 32
    .line 33
    invoke-virtual {v2, p1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    return v0

    .line 40
    :cond_2
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, LH/z;->a:LH/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LH/n;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0xd9

    .line 8
    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    iget-object v1, p0, LH/z;->b:Landroid/net/Uri;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/net/Uri;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    return v1
.end method
