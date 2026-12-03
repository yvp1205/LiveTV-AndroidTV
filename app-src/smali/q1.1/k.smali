.class public final synthetic Lq1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll1/b;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lq1/o;


# direct methods
.method public synthetic constructor <init>(Lq1/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lq1/k;->j:I

    iput-object p1, p0, Lq1/k;->k:Lq1/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;LC/d;)V
    .locals 5

    .line 1
    iget v0, p0, Lq1/k;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lq1/k;->k:Lq1/o;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    iget-object p1, p1, Lq1/o;->d:Lv/p;

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    check-cast v1, Lv/D;

    .line 17
    .line 18
    invoke-virtual {v1}, Lv/D;->j()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast p1, Lv/D;

    .line 27
    .line 28
    invoke-virtual {p1}, Lv/D;->e()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v2, Lq1/i;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v1, v2, Lq1/i;->a:Ljava/lang/Long;

    .line 42
    .line 43
    iput-object p1, v2, Lq1/i;->b:Ljava/lang/Long;

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    invoke-virtual {v0, p1, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    invoke-static {p1}, Le1/d;->O(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :goto_0
    invoke-virtual {p2, v0}, LC/d;->J(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_0
    iget-object v0, p0, Lq1/k;->k:Lq1/o;

    .line 60
    .line 61
    new-instance v1, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    check-cast p1, Ljava/util/ArrayList;

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Ljava/lang/Long;

    .line 74
    .line 75
    :try_start_1
    iget-object v0, v0, Lq1/o;->d:Lv/p;

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 78
    .line 79
    .line 80
    move-result-wide v3

    .line 81
    check-cast v0, LZ/d;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    move-object p1, v0

    .line 87
    check-cast p1, Lv/D;

    .line 88
    .line 89
    invoke-virtual {p1}, Lv/D;->i()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-virtual {v0, v3, v4, p1}, LZ/d;->c(JI)V

    .line 94
    .line 95
    .line 96
    const/4 p1, 0x0

    .line 97
    invoke-virtual {v1, v2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :catchall_1
    move-exception p1

    .line 102
    invoke-static {p1}, Le1/d;->O(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    :goto_1
    invoke-virtual {p2, v1}, LC/d;->J(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :pswitch_1
    iget-object p1, p0, Lq1/k;->k:Lq1/o;

    .line 111
    .line 112
    new-instance v0, Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 115
    .line 116
    .line 117
    :try_start_2
    iget-object p1, p1, Lq1/o;->d:Lv/p;

    .line 118
    .line 119
    check-cast p1, LZ/d;

    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    check-cast p1, Lv/D;

    .line 125
    .line 126
    invoke-virtual {p1}, Lv/D;->D()V

    .line 127
    .line 128
    .line 129
    iget-object v1, p1, Lv/D;->y:Lv/e;

    .line 130
    .line 131
    invoke-virtual {p1}, Lv/D;->D()V

    .line 132
    .line 133
    .line 134
    iget-object v2, p1, Lv/D;->b0:Lv/b0;

    .line 135
    .line 136
    iget v2, v2, Lv/b0;->e:I

    .line 137
    .line 138
    const/4 v3, 0x0

    .line 139
    invoke-virtual {v1, v2, v3}, Lv/e;->d(IZ)I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    const/4 v2, -0x1

    .line 144
    if-ne v1, v2, :cond_0

    .line 145
    .line 146
    const/4 v2, 0x2

    .line 147
    goto :goto_2

    .line 148
    :cond_0
    const/4 v2, 0x1

    .line 149
    :goto_2
    invoke-virtual {p1, v1, v2, v3}, Lv/D;->A(IIZ)V

    .line 150
    .line 151
    .line 152
    const/4 p1, 0x0

    .line 153
    invoke-virtual {v0, v3, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :catchall_2
    move-exception p1

    .line 158
    invoke-static {p1}, Le1/d;->O(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    :goto_3
    invoke-virtual {p2, v0}, LC/d;->J(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :pswitch_2
    iget-object p1, p0, Lq1/k;->k:Lq1/o;

    .line 167
    .line 168
    new-instance v0, Ljava/util/ArrayList;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 171
    .line 172
    .line 173
    :try_start_3
    iget-object p1, p1, Lq1/o;->d:Lv/p;

    .line 174
    .line 175
    check-cast p1, LZ/d;

    .line 176
    .line 177
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    check-cast p1, Lv/D;

    .line 181
    .line 182
    invoke-virtual {p1}, Lv/D;->D()V

    .line 183
    .line 184
    .line 185
    iget-object v1, p1, Lv/D;->y:Lv/e;

    .line 186
    .line 187
    invoke-virtual {p1}, Lv/D;->D()V

    .line 188
    .line 189
    .line 190
    iget-object v2, p1, Lv/D;->b0:Lv/b0;

    .line 191
    .line 192
    iget v2, v2, Lv/b0;->e:I

    .line 193
    .line 194
    const/4 v3, 0x1

    .line 195
    invoke-virtual {v1, v2, v3}, Lv/e;->d(IZ)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    const/4 v2, -0x1

    .line 200
    if-ne v1, v2, :cond_1

    .line 201
    .line 202
    const/4 v2, 0x2

    .line 203
    goto :goto_4

    .line 204
    :cond_1
    move v2, v3

    .line 205
    :goto_4
    invoke-virtual {p1, v1, v2, v3}, Lv/D;->A(IIZ)V

    .line 206
    .line 207
    .line 208
    const/4 p1, 0x0

    .line 209
    const/4 v1, 0x0

    .line 210
    invoke-virtual {v0, p1, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 211
    .line 212
    .line 213
    goto :goto_5

    .line 214
    :catchall_3
    move-exception p1

    .line 215
    invoke-static {p1}, Le1/d;->O(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    :goto_5
    invoke-virtual {p2, v0}, LC/d;->J(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :pswitch_3
    iget-object v0, p0, Lq1/k;->k:Lq1/o;

    .line 224
    .line 225
    new-instance v1, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 228
    .line 229
    .line 230
    check-cast p1, Ljava/util/ArrayList;

    .line 231
    .line 232
    const/4 v2, 0x0

    .line 233
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    check-cast p1, Ljava/lang/Double;

    .line 238
    .line 239
    :try_start_4
    invoke-virtual {v0, p1}, Lq1/o;->d(Ljava/lang/Double;)V

    .line 240
    .line 241
    .line 242
    const/4 p1, 0x0

    .line 243
    invoke-virtual {v1, v2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 244
    .line 245
    .line 246
    goto :goto_6

    .line 247
    :catchall_4
    move-exception p1

    .line 248
    invoke-static {p1}, Le1/d;->O(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    :goto_6
    invoke-virtual {p2, v1}, LC/d;->J(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :pswitch_4
    iget-object v0, p0, Lq1/k;->k:Lq1/o;

    .line 257
    .line 258
    new-instance v1, Ljava/util/ArrayList;

    .line 259
    .line 260
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 261
    .line 262
    .line 263
    check-cast p1, Ljava/util/ArrayList;

    .line 264
    .line 265
    const/4 v2, 0x0

    .line 266
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    check-cast p1, Ljava/lang/Double;

    .line 271
    .line 272
    :try_start_5
    invoke-virtual {v0, p1}, Lq1/o;->f(Ljava/lang/Double;)V

    .line 273
    .line 274
    .line 275
    const/4 p1, 0x0

    .line 276
    invoke-virtual {v1, v2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 277
    .line 278
    .line 279
    goto :goto_7

    .line 280
    :catchall_5
    move-exception p1

    .line 281
    invoke-static {p1}, Le1/d;->O(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    :goto_7
    invoke-virtual {p2, v1}, LC/d;->J(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :pswitch_5
    iget-object v0, p0, Lq1/k;->k:Lq1/o;

    .line 290
    .line 291
    new-instance v1, Ljava/util/ArrayList;

    .line 292
    .line 293
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 294
    .line 295
    .line 296
    check-cast p1, Ljava/util/ArrayList;

    .line 297
    .line 298
    const/4 v2, 0x0

    .line 299
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    check-cast p1, Ljava/lang/Boolean;

    .line 304
    .line 305
    :try_start_6
    invoke-virtual {v0, p1}, Lq1/o;->c(Ljava/lang/Boolean;)V

    .line 306
    .line 307
    .line 308
    const/4 p1, 0x0

    .line 309
    invoke-virtual {v1, v2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 310
    .line 311
    .line 312
    goto :goto_8

    .line 313
    :catchall_6
    move-exception p1

    .line 314
    invoke-static {p1}, Le1/d;->O(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    :goto_8
    invoke-virtual {p2, v1}, LC/d;->J(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    return-void

    .line 322
    nop

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
