import React, {useEffect, useState} from 'react';
import SockJS from 'sockjs-client';
import { Client } from '@stomp/stompjs';

function App() {
  const [lights, setLights] = useState([]);

  useEffect(()=>{
    fetch('/api/traffic-lights').then(r=>r.json()).then(setLights);
    const socket = new SockJS('/ws');
    const client = new Client({ webSocketFactory: () => socket, debug: false });
    client.onConnect = () => {
      client.subscribe('/topic/traffic-updates', message => {
        const payload = JSON.parse(message.body);
        setLights(prev => prev.map(l => l.id === payload.id ? payload : l));
      });
    };
    client.activate();
    return () => client.deactivate();
  }, []);

  const setMode = async (id, mode) => {
    await fetch(`/api/traffic-lights/${id}/mode?mode=${mode}`, {method:'PUT'});
    const res = await fetch('/api/traffic-lights'); setLights(await res.json());
  };

  const setState = async (id, state) => {
    await fetch(`/api/traffic-lights/${id}/state?state=${state}`, {method:'PUT'});
    const res = await fetch('/api/traffic-lights'); setLights(await res.json());
  };

  return (<div style={{padding:20}}>
    <h1>React Traffic Dashboard</h1>
    {lights.map(l => (
      <div key={l.id} style={{border:'1px solid #ccc', padding:10, marginBottom:10}}>
        <h3>{l.location} (id:{l.id})</h3>
        <p>State: <strong>{l.currentState}</strong></p>
        <p>Mode: {l.mode}</p>
        <button onClick={()=>setMode(l.id,'AUTO')}>AUTO</button>
        <button onClick={()=>setMode(l.id,'MANUAL')}>MANUAL</button>
        <button onClick={()=>setState(l.id,'RED')}>RED</button>
        <button onClick={()=>setState(l.id,'GREEN')}>GREEN</button>
        <button onClick={()=>setState(l.id,'YELLOW')}>YELLOW</button>
      </div>
    ))}
  </div>);
}

export default App;
