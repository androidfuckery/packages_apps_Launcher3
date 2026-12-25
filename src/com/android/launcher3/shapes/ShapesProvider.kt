/*
 * Copyright (C) 2025 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.launcher3.shapes

import com.android.launcher3.Flags as LauncherFlags
import com.android.launcher3.R

object ShapesProvider {
    private const val CIRCLE_PATH = 
        "M50 0A50 50,0,1,1,50 100A50 50,0,1,1,50 0"
    private const val SQUIRCLE_PATH = 
        "M50,0 C10,0 0,10 0,50 0,90 10,100 50,100 90,100 100,90 100,50 100,10 90,0 50,0 Z"
    private const val ROUNDED_RECT_PATH = 
        "M24 0H76A24 24 0 0 1 100 24V76A24 24 0 0 1 76 100H24A24 24 0 0 1 0 76V24A24 24 0 0 1 24 0Z"
    private const val SQUARE_PATH =
        "M50,0L100,0 100,100 0,100 0,0z"
    const val CIRCLE_KEY = "circle"
    const val SQUIRCLE_KEY = "squircle"
    const val ROUNDED_RECT_KEY = "rounded rect"
    const val SQUARE_KEY = "square"

    val iconShapes: Array<IconShapeModel> =
        if (LauncherFlags.enableLauncherIconShapes()) {
            arrayOf(
                IconShapeModel(
                    key = CIRCLE_KEY,
                    titleId = R.string.circle_shape_title,
                    pathString = CIRCLE_PATH,
                ),
                IconShapeModel(
                    key = SQUIRCLE_KEY,
                    titleId = R.string.squircle_shape_title,
                    pathString = SQUIRCLE_PATH,
                ),
                IconShapeModel(
                    key = ROUNDED_RECT_KEY,
                    titleId = R.string.rounded_rect_shape_title,
                    pathString = ROUNDED_RECT_PATH,
                ),
                IconShapeModel(
                    key = SQUARE_KEY,
                    titleId = R.string.square_shape_title,
                    pathString = SQUARE_PATH,
                ),
            )
        } else {
            arrayOf(
                IconShapeModel(
                    key = CIRCLE_KEY,
                    titleId = R.string.circle_shape_title,
                    pathString = CIRCLE_PATH,
                )
            )
        }
}
