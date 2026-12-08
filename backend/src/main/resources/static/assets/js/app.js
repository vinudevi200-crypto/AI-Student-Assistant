import { api } from './api.js';
import { renderDashboard } from './modules/dashboard.js';
import { renderNotes } from './modules/notes.js';
import { renderQuiz } from './modules/quiz.js';
import { renderPlanner } from './modules/planner.js';
import { renderTasks } from './modules/tasks.js';
import { renderProfile } from './modules/profile.js';

export function toast(message,type='success'){const region=document.getElementById('toast-region');const el=document.createElement('div');el.className=`toast ${type}`;el.textContent=message;region.append(el);setTimeout(()=>el.remove(),3500)}
export function escapeHtml(value=''){const div=document.createElement('div');div.textContent=String(value);return div.innerHTML}
export function confirmAction(message){return window.confirm(message)}

const renderers={dashboard:renderDashboard,notes:renderNotes,quiz:renderQuiz,planner:renderPlanner,tasks:renderTasks,profile:renderProfile};
const titles={dashboard:'Dashboard',notes:'Study Notes',quiz:'Quiz Generator',planner:'Study Planner',tasks:'To-do List',profile:'Profile'};
async function loadProfile(){try{const p=await api('/profile');for(const id of ['nav-name','nav-avatar','top-avatar']){const el=document.getElementById(id);if(el)el.textContent=id==='nav-name'?p.name:(p.name?.[0]||'S').toUpperCase();}}catch{}}
async function route(){const hash=location.hash.replace('#','')||'dashboard';const routeName=renderers[hash]?hash:'dashboard';document.querySelectorAll('[data-route]').forEach(a=>a.classList.toggle('active',a.dataset.route===routeName));document.getElementById('page-title').textContent=titles[routeName];document.getElementById('app').innerHTML='<div class="loading"><span class="spinner"></span>Loading...</div>';await renderers[routeName](document.getElementById('app'));loadProfile();}
window.addEventListener('hashchange',route);document.getElementById('current-date').textContent=new Intl.DateTimeFormat('en',{weekday:'long',month:'long',day:'numeric'}).format(new Date());route();
