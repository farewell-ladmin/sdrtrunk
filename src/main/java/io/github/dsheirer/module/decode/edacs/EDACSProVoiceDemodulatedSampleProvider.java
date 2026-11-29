/*
 * *****************************************************************************
 * Copyright (C) 2014-2026 Dennis Sheirer
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 * ****************************************************************************
 */

package io.github.dsheirer.module.decode.edacs;

import io.github.dsheirer.module.Module;
import io.github.dsheirer.sample.Listener;
import io.github.dsheirer.sample.real.IRealBufferProvider;

/**
 * Provides the demodulated samples of a ProVoice traffic channel to the processing chain, for the traffic demodulated
 * audio recorder.
 *
 * This is a module of its own because the ProVoice decoder provides its symbols as a byte buffer provider, and a class
 * can't be both a byte buffer provider and a real buffer provider: the two interfaces declare the same method.
 */
public class EDACSProVoiceDemodulatedSampleProvider extends Module implements IRealBufferProvider, Listener<float[]>
{
    private Listener<float[]> mBufferListener;

    @Override
    public void receive(float[] samples)
    {
        Listener<float[]> listener = mBufferListener;

        if(listener != null)
        {
            listener.receive(samples);
        }
    }

    @Override
    public void setBufferListener(Listener<float[]> listener)
    {
        mBufferListener = listener;
    }

    @Override
    public void removeBufferListener()
    {
        mBufferListener = null;
    }

    @Override
    public void reset()
    {
    }

    @Override
    public void start()
    {
    }

    @Override
    public void stop()
    {
    }
}
