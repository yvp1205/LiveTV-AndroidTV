.class public final synthetic LH/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LH/k;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 4

    .line 1
    iget v0, p0, LH/k;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ly0/c;

    .line 7
    .line 8
    check-cast p2, Ly0/c;

    .line 9
    .line 10
    iget-wide v0, p1, Ly0/c;->b:J

    .line 11
    .line 12
    iget-wide p1, p2, Ly0/c;->b:J

    .line 13
    .line 14
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :pswitch_0
    check-cast p1, Ly0/d;

    .line 20
    .line 21
    check-cast p2, Ly0/d;

    .line 22
    .line 23
    iget-object p1, p1, Ly0/d;->a:Ly0/e;

    .line 24
    .line 25
    iget p1, p1, Ly0/e;->b:I

    .line 26
    .line 27
    iget-object p2, p2, Ly0/d;->a:Ly0/e;

    .line 28
    .line 29
    iget p2, p2, Ly0/e;->b:I

    .line 30
    .line 31
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :pswitch_1
    check-cast p1, Lz/b;

    .line 37
    .line 38
    check-cast p2, Lz/b;

    .line 39
    .line 40
    iget v0, p1, Lz/b;->c:I

    .line 41
    .line 42
    iget v1, p2, Lz/b;->c:I

    .line 43
    .line 44
    invoke-static {v0, v1}, Ljava/lang/Integer;->compare(II)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object p1, p1, Lz/b;->b:Ljava/lang/String;

    .line 52
    .line 53
    iget-object p2, p2, Lz/b;->b:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    :goto_0
    return v0

    .line 60
    :pswitch_2
    check-cast p1, Lr0/d;

    .line 61
    .line 62
    check-cast p2, Lr0/d;

    .line 63
    .line 64
    iget p2, p2, Lr0/d;->b:I

    .line 65
    .line 66
    iget p1, p1, Lr0/d;->b:I

    .line 67
    .line 68
    invoke-static {p2, p1}, Ljava/lang/Integer;->compare(II)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    return p1

    .line 73
    :pswitch_3
    check-cast p1, LP/t;

    .line 74
    .line 75
    check-cast p2, LP/t;

    .line 76
    .line 77
    iget p1, p1, LP/t;->c:F

    .line 78
    .line 79
    iget p2, p2, LP/t;->c:F

    .line 80
    .line 81
    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    return p1

    .line 86
    :pswitch_4
    check-cast p1, LP/t;

    .line 87
    .line 88
    check-cast p2, LP/t;

    .line 89
    .line 90
    iget p1, p1, LP/t;->a:I

    .line 91
    .line 92
    iget p2, p2, LP/t;->a:I

    .line 93
    .line 94
    sub-int/2addr p1, p2

    .line 95
    return p1

    .line 96
    :pswitch_5
    check-cast p1, LO/q;

    .line 97
    .line 98
    check-cast p2, LO/q;

    .line 99
    .line 100
    iget-boolean v0, p1, LO/q;->n:Z

    .line 101
    .line 102
    iget v1, p1, LO/q;->s:I

    .line 103
    .line 104
    if-eqz v0, :cond_1

    .line 105
    .line 106
    iget-boolean v0, p1, LO/q;->q:Z

    .line 107
    .line 108
    if-eqz v0, :cond_1

    .line 109
    .line 110
    sget-object v0, LO/r;->i:LS0/Y;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_1
    sget-object v0, LO/r;->i:LS0/Y;

    .line 114
    .line 115
    invoke-virtual {v0}, LS0/Y;->a()LS0/Y;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    :goto_1
    iget-object v2, p1, LO/q;->o:LO/j;

    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    iget p1, p1, LO/q;->t:I

    .line 125
    .line 126
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iget v2, p2, LO/q;->t:I

    .line 131
    .line 132
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    sget-object v3, LS0/z;->a:LS0/x;

    .line 137
    .line 138
    invoke-virtual {v3, p1, v2, v0}, LS0/z;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LS0/z;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    iget p2, p2, LO/q;->s:I

    .line 147
    .line 148
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {p1, v1, p2, v0}, LS0/z;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LS0/z;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, LS0/z;->e()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    return p1

    .line 161
    :pswitch_6
    check-cast p1, LO/q;

    .line 162
    .line 163
    check-cast p2, LO/q;

    .line 164
    .line 165
    invoke-static {p1, p2}, LO/q;->c(LO/q;LO/q;)I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    return p1

    .line 170
    :pswitch_7
    check-cast p1, Ljava/util/List;

    .line 171
    .line 172
    check-cast p2, Ljava/util/List;

    .line 173
    .line 174
    const/4 v0, 0x0

    .line 175
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    check-cast p1, LO/n;

    .line 180
    .line 181
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    check-cast p2, LO/n;

    .line 186
    .line 187
    invoke-virtual {p1, p2}, LO/n;->c(LO/n;)I

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    return p1

    .line 192
    :pswitch_8
    check-cast p1, Ljava/util/List;

    .line 193
    .line 194
    check-cast p2, Ljava/util/List;

    .line 195
    .line 196
    new-instance v0, LH/k;

    .line 197
    .line 198
    const/4 v1, 0x7

    .line 199
    invoke-direct {v0, v1}, LH/k;-><init>(I)V

    .line 200
    .line 201
    .line 202
    invoke-static {p1, v0}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, LO/q;

    .line 207
    .line 208
    new-instance v1, LH/k;

    .line 209
    .line 210
    const/4 v2, 0x7

    .line 211
    invoke-direct {v1, v2}, LH/k;-><init>(I)V

    .line 212
    .line 213
    .line 214
    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v1, LO/q;

    .line 219
    .line 220
    invoke-static {v0, v1}, LO/q;->c(LO/q;LO/q;)I

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    invoke-static {v0}, LS0/x;->f(I)LS0/z;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    invoke-virtual {v0, v1, v2}, LS0/z;->a(II)LS0/z;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    new-instance v1, LH/k;

    .line 241
    .line 242
    const/16 v2, 0x8

    .line 243
    .line 244
    invoke-direct {v1, v2}, LH/k;-><init>(I)V

    .line 245
    .line 246
    .line 247
    invoke-static {p1, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    check-cast p1, LO/q;

    .line 252
    .line 253
    new-instance v1, LH/k;

    .line 254
    .line 255
    invoke-direct {v1, v2}, LH/k;-><init>(I)V

    .line 256
    .line 257
    .line 258
    invoke-static {p2, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    check-cast p2, LO/q;

    .line 263
    .line 264
    new-instance v1, LH/k;

    .line 265
    .line 266
    invoke-direct {v1, v2}, LH/k;-><init>(I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v0, p1, p2, v1}, LS0/z;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)LS0/z;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-virtual {p1}, LS0/z;->e()I

    .line 274
    .line 275
    .line 276
    move-result p1

    .line 277
    return p1

    .line 278
    :pswitch_9
    check-cast p1, Ljava/util/List;

    .line 279
    .line 280
    check-cast p2, Ljava/util/List;

    .line 281
    .line 282
    invoke-static {p1}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    check-cast p1, LO/f;

    .line 287
    .line 288
    invoke-static {p2}, Ljava/util/Collections;->max(Ljava/util/Collection;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    check-cast p2, LO/f;

    .line 293
    .line 294
    invoke-virtual {p1, p2}, LO/f;->c(LO/f;)I

    .line 295
    .line 296
    .line 297
    move-result p1

    .line 298
    return p1

    .line 299
    :pswitch_a
    check-cast p1, Ljava/util/List;

    .line 300
    .line 301
    check-cast p2, Ljava/util/List;

    .line 302
    .line 303
    const/4 v0, 0x0

    .line 304
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    check-cast p1, LO/g;

    .line 309
    .line 310
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object p2

    .line 314
    check-cast p2, LO/g;

    .line 315
    .line 316
    iget p1, p1, LO/g;->o:I

    .line 317
    .line 318
    iget p2, p2, LO/g;->o:I

    .line 319
    .line 320
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 321
    .line 322
    .line 323
    move-result p1

    .line 324
    return p1

    .line 325
    :pswitch_b
    check-cast p1, Ljava/lang/Integer;

    .line 326
    .line 327
    check-cast p2, Ljava/lang/Integer;

    .line 328
    .line 329
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    const/4 v1, -0x1

    .line 334
    if-ne v0, v1, :cond_2

    .line 335
    .line 336
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 337
    .line 338
    .line 339
    move-result p1

    .line 340
    if-ne p1, v1, :cond_4

    .line 341
    .line 342
    const/4 v1, 0x0

    .line 343
    goto :goto_2

    .line 344
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-ne v0, v1, :cond_3

    .line 349
    .line 350
    const/4 v1, 0x1

    .line 351
    goto :goto_2

    .line 352
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 353
    .line 354
    .line 355
    move-result p1

    .line 356
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 357
    .line 358
    .line 359
    move-result p2

    .line 360
    sub-int v1, p1, p2

    .line 361
    .line 362
    :cond_4
    :goto_2
    return v1

    .line 363
    :pswitch_c
    check-cast p1, Lo/n;

    .line 364
    .line 365
    check-cast p2, Lo/n;

    .line 366
    .line 367
    iget p2, p2, Lo/n;->j:I

    .line 368
    .line 369
    iget p1, p1, Lo/n;->j:I

    .line 370
    .line 371
    sub-int/2addr p2, p1

    .line 372
    return p2

    .line 373
    :pswitch_d
    check-cast p1, LH/l;

    .line 374
    .line 375
    check-cast p2, LH/l;

    .line 376
    .line 377
    iget-object p1, p1, LH/l;->a:LH/j;

    .line 378
    .line 379
    iget p1, p1, LH/j;->c:I

    .line 380
    .line 381
    iget-object p2, p2, LH/l;->a:LH/j;

    .line 382
    .line 383
    iget p2, p2, LH/j;->c:I

    .line 384
    .line 385
    invoke-static {p1, p2}, LH/m;->b(II)I

    .line 386
    .line 387
    .line 388
    move-result p1

    .line 389
    return p1

    .line 390
    nop

    .line 391
    :pswitch_data_0
    .packed-switch 0x0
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
