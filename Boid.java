package GameController.fish;
import util.collision.*;

import javax.microedition.lcdui.Graphics;

import GameController.Modifiers;
import GameController.River;

import util.Drawable;
import util.FourCC;
import util.Hash;
import util.MathUtil;
import util.SortedList;
import util.collision.Sprite;
import core.R;

public class Boid 
{
	private static final int I_VEC2_VELOCITY = 0 + Drawable.TOTAL;
	private static final int I_VEC2_POSITION = 1 + Drawable.TOTAL;
	
	private static final int I_VEC_WAYPOINTS = 2 + Drawable.TOTAL;
		
	private static final int I_VEC_BOIDSGROUP = 3 + Drawable.TOTAL;
	private static final int I_VEC_LASTGROUP = 4 + Drawable.TOTAL;
	
	//Constants used to turn on certain behaviours
	private static final float ACTIVE = 1.0f;
	private static final float INACTIVE = 0.0f;
	private static final float COUNTER = -1.0f;
	
	private static final int I_FLT_ACTIVE1 = 5 + Drawable.TOTAL;
	private static final int I_FLT_ACTIVE2 = 6 + Drawable.TOTAL;
	private static final int I_FLT_ACTIVE3 = 7 + Drawable.TOTAL;
	
	public static final int NONE = -1;
	public static final int CLOSE_COVER = 0;
	public static final int FAR_COVER = 2;
	
	public static final int I_RTTI = 8 + Drawable.TOTAL;

	public static final int IAMNOT = 0;
	public static final int IAM    = 1;
	public static final int I_AM_DEAD = 9 + Drawable.TOTAL;
	
	public static final int I_VALUE = 10 + Drawable.TOTAL;
	
	/** The GameController.Level object reference... ALL THE WAY OUT HERE!!! */
	public static final int I_LEVEL = 11 + Drawable.TOTAL;
	
	
	public static final int I_Boid_Group = 12 + Drawable.TOTAL;
		
	/** Total number of integers used by Boid */
	public static final int I_TOTAL = 13 + Drawable.TOTAL;
	
	/** List of supported RTTIs for the Boids.  They are here so that no
	 * conflicts occur.
	 */
	public static final int RTTI_BOID = 0x1;
	public static final int RTTI_SUBORDINATEFISH = 0x10;
	public static final int RTTI_LEADERFISH = 0x1000;
	

	/** FCC Codes */
	/** Note the size of the boid group does not account for the leader fish */
	/** <b>sbpx</b> Initial X-location for the boid */
	private static final int FCC_SUB_PX = 's' << 24 | 'b' << 16 | 'p' << 8 | 'x';
	/** <b>sbpy</b> Initial Y-location for the boid */
	private static final int FCC_SUB_PY = 's' << 24 | 'b' << 16 | 'p' << 8 | 'y';
	/** <b>sbux</b> Initial X-velocity for the boid */
	private static final int FCC_SUB_UX = 's' << 24 | 'b' << 16 | 'u' << 8 | 'x';
	/** <b>sbuy</b> Initial Y-velocity for the boid */
	private static final int FCC_SUB_UY = 's' << 24 | 'b' << 16 | 'u' << 8 | 'y';
	
	public static void onPaint(int o, Graphics g)
	{
		 
		
		switch(R.i[o + I_RTTI])
		{
		case RTTI_SUBORDINATEFISH:
			SubordinateFish.onPaint(o, g);
			break;
		}
		
		 
	}
	
	/**
	 * Calls the onFrame of a given Boid
	 * @param o			Instance of the Boid
	 * @param river		Instance of the river
	 */
	public static void onFrame(int o, int river)
	{
		 
		
		switch(R.i[o + I_RTTI])
		{
		case RTTI_SUBORDINATEFISH:
			SubordinateFish.onFrame(o, river);
			break;
		case RTTI_LEADERFISH:
			LeaderFish.onFrame(o);
			break;
		}
		
		 
	}
	
	
	/**
	 * Returns 0 if this is a goal fish
	 * @param o		Instance of a Boid (or subclass of Boid)
	 * @return		An integer, 0 if a goal fish...
	 */
	public static int getBoidType(int o)
	{
		int result = -1;
		
		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
		{
			int ft = SubordinateFish.getFishTemplate(o);
			result = FishTemplate.getType(ft);
		}
		
		return result;
	}
	
	/**
	 * Called when the lure hits the water
	 * @param o		Instance of the Boid
	 * @param x		X location of the lure
	 * @param y		Y location of the lure
	 */
	public static void scare(int o, float x, float y)
	{
		 
		
		switch(R.i[o + I_RTTI])
		{
		case RTTI_SUBORDINATEFISH:
			SubordinateFish.scare(o, x, y);
			break;
		}
		
		 
	}
	
	public static void sees(int o, int oLure, int oAbs)
	{
		 
		
		switch(R.i[o + I_RTTI])
		{
		case RTTI_SUBORDINATEFISH:
			SubordinateFish.sees(o, oLure, oAbs);
			break;
		}
		
		 
	}
	
	public static void lostInterest(int o)
	{
		 
		
		switch(R.i[o + I_RTTI])
		{
		case RTTI_SUBORDINATEFISH:
			SubordinateFish.lostInterest(o);
			break;
		}
		
		 
	}
	
	public static void hook(int o, int oLure, int oLine, int oLevel, int oAbs)
	{
		 
		
		switch(R.i[o + I_RTTI])
		{
		case RTTI_SUBORDINATEFISH:
			SubordinateFish.hook(o, oLure, oLine, oLevel, oAbs);
			break;
		}
		
		 
	}
	
	public static void setCoords(int o, float pX, float pY, float uX, float uY)
	{
		 
		//Assert.Assert(R.i[o+I_RTTI], "EVIL");
		System.out.println("Addr Vec2_v: " + R.i[o+I_VEC2_VELOCITY] + " Addr Vec2_p: " + R.i[o+I_VEC2_POSITION]);
		Vector2.set(R.i[o+I_VEC2_VELOCITY], uX, uY);
		System.out.println("Not veclocity");
		Vector2.set(R.i[o+I_VEC2_POSITION], pX, pY);
//		alloc(o, Boid.RTTI_BOID, pX, pY, uX, uY);
	}
	
	
	/**
	 * Allocates a Boid from a hash.
	 * @param o		Instance of the super-boid
	 * @param hash	The hash itself
	 * @param rtti	The Run-Time-Type-Identifier.
	 */
	static void allocFromHash(int o, int hash, int rtti)
	{
		alloc(o, RTTI_SUBORDINATEFISH, Hash.getValue(hash, FCC_SUB_PX), 
									   Hash.getValue(hash, FCC_SUB_PY), 
									   Hash.getValue(hash, FCC_SUB_UX), 
									   Hash.getValue(hash, FCC_SUB_UY));
	}
	
	/** 
	 * This method should only be used internally (eg - be private).  Marked
	 * as deprecated to prevent future uses so that it may be migrated to
	 * a private function
	 * @deprecated */
	public static void alloc(int o, int rtti, float pX, float pY, float uX, float uY)
	{
		Drawable.alloc(o, Drawable.RTTI_BOID);
				
		R.i[o + I_VEC2_VELOCITY] = -1;
		R.i[o + I_VEC2_POSITION] = -1;
		R.i[o + I_VEC_WAYPOINTS] = -1;
		R.i[o + I_VEC_BOIDSGROUP] = -1;
		R.i[o + I_VEC_LASTGROUP] = -1;
		 
		R.i[o + I_RTTI] = rtti;
		
		R.i[o + I_VEC2_VELOCITY] = Vector2.alloc(uX, uY);
		R.i[o + I_VEC2_POSITION] = Vector2.alloc(pX, pY);
		
		//System.out.println("Vec2_V addr: " + R.i[o+I_VEC2_VELOCITY] + " Vec2_P addr: " + R.i[o+I_VEC2_POSITION]);
		R.i[o + I_FLT_ACTIVE1] = R.allocFloat(1);
		R.f[R.i[o + I_FLT_ACTIVE1]] = ACTIVE;
		R.i[o + I_FLT_ACTIVE2] = R.allocFloat(1);
		R.f[R.i[o + I_FLT_ACTIVE2]] = ACTIVE;
		R.i[o + I_FLT_ACTIVE3] = R.allocFloat(1);
		R.f[R.i[o + I_FLT_ACTIVE3]] = ACTIVE;
		
		R.i[o + I_AM_DEAD] = IAMNOT;
		
		R.i[o + I_VALUE] = 100;
		
		R.i[o + I_LEVEL] = -1;
	}
	
	public static int alloc(float pX, float pY, float uX, float uY)
	{
		int o = R.allocInt(I_TOTAL);
		
		alloc(o, Boid.RTTI_BOID, pX, pY, uX, uY);
		
		return o;
	}
	
	/**
	 * Copy construct
	 * @param b
	 * @return
	 */
//#ifdef DBG
//#	public static int alloc(int b)
//#	{
//#		int o = R.allocInt(I_TOTAL);
//#		alloc(o,b);
//#		
//#		return o;
//#	}
//#endif
	
//#ifdef DBG
//#	public static void alloc(int o, int b)
//#	{
//#		Drawable.copy(o, b);
//#		
//#		R.i[o + I_VEC2_VELOCITY] = Vector2.alloc(R.i[b + I_VEC2_VELOCITY]);
//#		R.i[o + I_VEC2_POSITION] = Vector2.alloc(R.i[b + I_VEC2_POSITION]);
//#		R.i[o + I_VEC_WAYPOINTS] = SortedList.shallowCopy(R.i[b + I_VEC_WAYPOINTS]);
//#		R.i[o + I_VEC_BOIDSGROUP]= R.i[b + I_VEC_BOIDSGROUP];
//#		R.i[o + I_VEC_LASTGROUP] = -1;
//#		 
//#		R.i[o + I_RTTI] = R.i[b + I_RTTI];
//#		
//#		R.i[o + I_VEC2_VELOCITY] = Vector2.alloc(R.i[b + I_VEC2_VELOCITY]);
//#		R.i[o + I_VEC2_POSITION] = Vector2.alloc(R.i[b + I_VEC2_POSITION]);
//#		
//#		//#System.out.println("Vec2_V addr: " + R.i[o+I_VEC2_VELOCITY] + " Vec2_P addr: " + R.i[o+I_VEC2_POSITION]);
//#		R.i[o + I_FLT_ACTIVE1] = R.allocFloat(1);
//#		R.f[R.i[o + I_FLT_ACTIVE1]] = R.f[R.i[b + I_FLT_ACTIVE1]];
//#		R.i[o + I_FLT_ACTIVE2] = R.allocFloat(1);
//#		R.f[R.i[o + I_FLT_ACTIVE2]] = R.f[R.i[b + I_FLT_ACTIVE2]];
//#		R.i[o + I_FLT_ACTIVE3] = R.allocFloat(1);
//#		R.f[R.i[o + I_FLT_ACTIVE3]] = R.f[R.i[b + I_FLT_ACTIVE3]];
//#		
//#		R.i[o + I_AM_DEAD] = R.i[b + I_AM_DEAD];
//#		
//#		R.i[o + I_VALUE] = R.i[b + I_VALUE];
//#		
//#		R.i[o + I_LEVEL] = R.i[b + I_LEVEL];
//#	}
//#endif
	
//#ifdef DBG
//#	public static void setChassingSpeed(int o, float speed)
//#	{
//#		 
//#		
//#		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
//#		{
//#			int ft = SubordinateFish.getFishTemplate(o);
//#			FishTemplate.setChassingSpeed(ft, speed);
//#		}
//#	}
//#endif
	
	public static float getChassingSpeed(int o)
	{
		 
		
		float spd = 0;
		
		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
		{
			int ft = SubordinateFish.getFishTemplate(o);
			spd = FishTemplate.getChassingSpeed(ft);
		}
		
		return spd;
	}
	
//#ifdef DBG
//#	public static void setCruisingSpeed(int o, float speed)
//#	{
//#		 
//#		
//#		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
//#		{
//#			int ft = SubordinateFish.getFishTemplate(o);
//#			FishTemplate.setCruissingSpeed(ft, speed);
//#		}
//#	}
//#endif
	
	public static float getCruisingSpeed(int o)
	{
		 
		
		float spd = 0;
		
		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
		{
			int ft = SubordinateFish.getFishTemplate(o);
			spd = FishTemplate.getCruissingSpeed(ft);
		}
		
		return spd;
	}
	
	public static void setWeight(int o, int weight)
	{
		 
		
		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
		{
			int ft = SubordinateFish.getFishTemplate(o);
			FishTemplate.setWeight(ft, weight);
		}
	}
	
	public static int getWeight(int o)
	{
		 
		int wgt = 0;
		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
		{
			int ft = SubordinateFish.getFishTemplate(o);
			wgt = FishTemplate.getWeight(ft);
		}
		return wgt;
	}
	
	public static void setLevel(int o, int level)
	{
		R.i[o + I_LEVEL] = level;
	}
	
	public static int getLevel(int o)
	{
		return R.i[o + I_LEVEL];
	}
	
//#ifdef DBG
//#	public static void setValue(int o, int value)
//#	{
//#		R.i[o + I_VALUE] = value;
//#	}
//#endif
	
//#ifdef DBG
//#	public static int getValue(int o)
//#	{
//#		return R.i[o + I_VALUE];
//#	}
//#endif
	
	public static void die(int o)
	{
		if(R.i[o + I_AM_DEAD] == IAMNOT)
			R.i[o + I_AM_DEAD] = IAM;
	}
	
	public static void undie(int o)
	{
		if(R.i[o + I_AM_DEAD] == IAM)
			R.i[o + I_AM_DEAD] = IAMNOT;
	}
	
	public static boolean isDead(int o)
	{
		return (R.i[o + I_AM_DEAD] == IAM);
	}
	
	public static void setBoidGroup(int o, int group)
	{
		R.i[o+I_Boid_Group] = group;
	}
	
	public static int getBoidGroup(int o)
	{
		return R.i[o+I_Boid_Group];
	}
	
	public static void setBoidGroupList(int o, int boidGroupVec)
	{
		R.i[o + Boid.I_VEC_BOIDSGROUP] = boidGroupVec;
	}
	
	public static int getBoidGroupList(int o)
	{
		return R.i[o + Boid.I_VEC_BOIDSGROUP];
	}
	
	public static void setLastGroupList(int o, int boidGroupVec)
	{
		 
		R.i[o + Boid.I_VEC_LASTGROUP] = boidGroupVec;
		 
	}
	
	public static int getLastGroupList(int o)
	{
		 
		return R.i[o + Boid.I_VEC_LASTGROUP];
	}
	
	/**
	 * Returns a list of waypoints in Array format
	 * @param o
	 * @return
	 */
	public static int getWayPoints(int o)
	{
		 
		
		int result = R.i[o + Boid.I_VEC_WAYPOINTS];
		 
		return result;
	}
	
	public static void setWayPoints(int o, int wayPointsVecP)
	{
		 
		
		R.i[o + Boid.I_VEC_WAYPOINTS] = wayPointsVecP;
		
		 
	}
	
//#ifdef DBG
//#	public static void setVisibilityRadius(int o, float v)
//#	{
//#		 
//#		
//#		if(getRTTI(o) == RTTI_SUBORDINATEFISH)
//#		{
//#			int ft = SubordinateFish.getFishTemplate(o);
//#			FishTemplate.setVisibilityRadius(ft, v);
//#		}
//#		
//#		 
//#	}
//#endif

	public static void setPosition(int o, float x, float y)
	{
		 
		
		Vector2.setUX(R.i[o + Boid.I_VEC2_POSITION], x);
		Vector2.setUY(R.i[o + Boid.I_VEC2_POSITION], y);
		
		 
	}
	
	/**
	 * Gets a Vector2 based position
	 * @param o
	 * @return
	 */
	public static int getPosition(int o)
	{
		return R.i[o + I_VEC2_POSITION];
	}
	
	public static int getVelocity(int o)
	{
		 
		return R.i[o + I_VEC2_VELOCITY];
	}
	
	public static int getSprite(int o)
	{
		switch(R.i[o + I_RTTI])
		{
		case RTTI_SUBORDINATEFISH:
			return o;
		}
		
		return -1;
	}
	
	public static float getVisibilityRadius(int o, int mod)
	{
		 
		
		float result = 0.0f;
		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
		{
			int ft = SubordinateFish.getFishTemplate(o);
			result = Modifiers.fishAttractionRadius(mod,FishTemplate.getVisibilityRadius(ft));
		}
		
		return result;
	}
	
	public static float getDistanceBetweenBoids(int o, int iVec2)
	{
		 
		
		float a1 = Vector2.getUX(iVec2);
		float b1 = Vector2.getUY(iVec2); 
		float a2 = Vector2.getUX(R.i[o + Boid.I_VEC2_POSITION]); 
		float b2 = Vector2.getUY(R.i[o + Boid.I_VEC2_POSITION]);
		float a = a1 - a2;
		float b = b1 - b2;
		double result = Math.sqrt(a*a+b*b);
		 
		return (float)result;
	}
	
	/**
	 * Applies the rules of the Boids
	 * @param o			Instance of the Boid
	 * @param template	Template of the Boid
	 * @param river		Instance of the river
	 * @param mult		Parameter to adjust Boid speed based on emotions.
	 */
	static void applyRules(int o, int template, int river, float mult)
	{
		 
		float[] v1, v2, v3;
		
		v1 = applyRule1(o);
		v2 = applyRule2(o);
		v3 = applyRule3(o);
	
		int i = R.i[o + I_FLT_ACTIVE1];
		int j = R.i[o + I_FLT_ACTIVE2];
		int k = R.i[o + I_FLT_ACTIVE3];
		
		v1[0]*=R.f[i];
		v1[1]*=R.f[i];
	
		v2[0]*=R.f[j];
		v2[1]*=R.f[j];
	
		v3[0]*=R.f[k];
		v3[1]*=R.f[k];
		
		v1[0] += v2[0] + v3[0];// + v4[0];
		v1[1] += v2[1] + v3[1];// + v4[0];
		
		
		
		v1[0]*=FishTemplate.velocityMultiplier(template)*100*mult;
		v1[1]*=FishTemplate.velocityMultiplier(template)*100*mult;
		Vector2.addUX(R.i[o + Boid.I_VEC2_VELOCITY], v1[0]);
		Vector2.addUY(R.i[o + Boid.I_VEC2_VELOCITY], v1[1]);
		Vector2.multiply(R.i[o + Boid.I_VEC2_VELOCITY], FishTemplate.velocitySlowScale(template));
		
		applyCollisions(o, R.i[o+I_VEC2_VELOCITY], R.i[o+I_VEC2_POSITION], river);
		Vector2.addI(R.i[o+I_VEC2_POSITION], R.i[o + Boid.I_VEC2_VELOCITY]);
		 
	}
	
	
	/**
	 * Applies collisions to the object o
	 * @param o			Object o (instance of boid)
	 * @param velocity	Vector2 of the velocity of the Boid
	 * @param position	Vector2 of the position of the Boid
	 * @param river		The river object that we're dealing with...
	 */
	private static boolean applyCollisions(int o, int velocity, int position, int river)
	{
		//Yank out the fish data...
		float x = Vector2.getUX(position);
		float y = Vector2.getUY(position);
		float x2 = Vector2.getUX(velocity);
		float y2 = Vector2.getUY(velocity);
		int cPos = River.collisionAt(river, (int)x, (int)y);
		int nPos = River.collisionAt(river, (int)(x+x2), (int)(y+y2));

		int iPPosX = (int)(x+x2-0.5f);
		int iPPosY = (int)(y+y2-0.5f);

		int nPPosX = River.collisionAt(river, iPPosX, (int)y);
		int nPPosY = River.collisionAt(river, (int)x, iPPosY);
		
		int iPosX = (int)(x+x2+0.5f);
		int iPosY = (int)(y+y2+0.5f);

		int nPosX = River.collisionAt(river, iPosX, (int)y);
		int nPosY = River.collisionAt(river, (int)x, iPosY);
		
		float fPosX = iPosX - (x+x2+0.5f);
		float fPosY = iPosY - (y+y2+0.5f);
		
		//Compute a general force (based on gradients)
		Vector2.addUX(velocity, (fPosX) * (nPosX - nPPosX)*1);
		Vector2.addUY(velocity, (fPosY) * (nPosY - nPPosY)*1);
		
		//Ok... ensure we are OK...
		if (cPos == 0)
		{
			//Flip the velocity as needed (easy algo)
			if (nPosX == 1 || (nPosY == 0 && nPosX == 0 && nPos == 1))
			{
				Vector2.setUX(velocity, -x2*0.5f);
			}
			
			if (nPosY == 1 || (nPosY == 0 && nPosX == 0 && nPos == 1))
			{
				Vector2.setUY(velocity, -y2*0.5f);
			}
			
			return true;
		}
		else
		{
			//System.out.println("Fish " + o + " in obstable ... waiting...");
			
			//Go to edges...
			if (River.collisionAt(river, (int)(x-32), (int)y) == 0)
				Vector2.setUX(velocity, x2 - 1);
			else 
			if (River.collisionAt(river, (int)(x+32), (int)y) == 0)
				Vector2.setUX(velocity, x2 + 1);
			else 
			if (River.collisionAt(river, (int)(x), (int)(y-32)) == 0)
				Vector2.setUY(velocity, y2 - 1);
			else 
			if (River.collisionAt(river, (int)(x-32), (int)(y+32)) == 0)
				Vector2.setUY(velocity, y2 + 1);
				
		}
		
		return false;
	}
	
	
	private static float[] applyRule1(int o)
	{
		 
		float[] pc = new float[]{0.0f, 0.0f};
		int vec = R.i[o + Boid.I_VEC_BOIDSGROUP];
		
		if(vec == -1)
			return pc;
		
		int n = 0;
		int bg = getBoidGroup(o);
		int size = 0;
		
		try
		{
			if(vec == BoidGroup.getBoidGroup(bg))
			{
				n = BoidGroup.getSumPositions(bg);
				
				pc[0] = Vector2.getUX(n) - Vector2.getUX(getPosition(o));
				pc[1] = Vector2.getUY(n) - Vector2.getUY(getPosition(o));
				
				pc[0]/= BoidGroup.getFishAlive(bg);
				pc[1]/= BoidGroup.getFishAlive(bg);
			}
			else
			{
				SortedList.resetCursor(vec);
				
				size = SortedList.size(vec);
				for(int i = 0; i < size; i++)
				{
					int c = SortedList.nextObj(vec);
					if(Boid.isDead(c))
						n++;
					if(o != c && !Boid.isDead(c))
					{				
						pc[0]+= Vector2.getUX(Boid.getPosition(c));
						pc[1]+= Vector2.getUY(Boid.getPosition(c));
					}
				}
				
				pc[0]/= size-1-n;
				pc[1]/= size-1-n;
			}
			
			pc[0]-=Vector2.getUX(R.i[o + Boid.I_VEC2_POSITION]);
			pc[1]-=Vector2.getUY(R.i[o + Boid.I_VEC2_POSITION]);
			
			pc[0]/=100.0f;
			pc[1]/=100.0f;

			return pc;
		}
		catch(Exception e)
		{
			System.out.println("Found Problem in Rule 1");
		}
		
		 
		return pc;
	}

	private static float[] applyRule2(int o)
	{
		 
		float[] c = new float[]{0.0f, 0.0f};
		
		try
		{
			if(R.i[o + Boid.I_VEC_BOIDSGROUP] == -1)
				return c;
			
			int vec = R.i[o + Boid.I_VEC_BOIDSGROUP];
			SortedList.resetCursor(vec);
			
			for(int i = 0; i < SortedList.size(vec); i++)
			{
				int d = SortedList.nextObj(vec);
				
				if(o != d && !Boid.isDead(d))
				{
					if(Vector2.calculateMagnitude(R.i[o + Boid.I_VEC2_POSITION], R.i[d + Boid.I_VEC2_POSITION]) < 25.0f)
					{
						float x = Vector2.getUX(R.i[d + Boid.I_VEC2_POSITION]) - Vector2.getUX(R.i[o + Boid.I_VEC2_POSITION]);
						float y = Vector2.getUY(R.i[d + Boid.I_VEC2_POSITION]) - Vector2.getUY(R.i[o + Boid.I_VEC2_POSITION]);
						c[0] -= x/10.0f;
						c[1] -= y/10.0f;
					}
				}
			}
			
			 
			return c;
		}
		catch(Exception e)
		{
			System.out.println("Found in Boid Rule 2");
		}
		
		 
		return c;
	}
	
	private static float[] applyRule3(int o)
	{
		 
		
		float[] p = new float[]{0.0f, 0.0f};
		int vec = R.i[o + Boid.I_VEC_BOIDSGROUP];
		
		if(vec == -1)
			return p;
		
		int n = 0;
		int bg = getBoidGroup(o);
		int size = 0;
		
		try
		{	
			if(vec == BoidGroup.getBoidGroup(bg))
			{
				n = BoidGroup.getSumVelocity(bg);
				
				p[0] = Vector2.getUX(n) - Vector2.getUX(getVelocity(o));
				p[1] = Vector2.getUY(n) - Vector2.getUY(getVelocity(o));
				
				p[0]/=BoidGroup.getFishAlive(bg);
				p[1]/=BoidGroup.getFishAlive(bg);
			}
			else
			{
				SortedList.resetCursor(vec);
				
				size = SortedList.size(vec);
				
				for(int i = 0; i < size; i++)
				{
					int d = SortedList.nextObj(vec);
					if(Boid.isDead(d))
						n++;
					if(o != d && !Boid.isDead(d))
					{
						p[0] += Vector2.getUX(R.i[o + Boid.I_VEC2_VELOCITY]);
						p[1] += Vector2.getUY(R.i[o + Boid.I_VEC2_VELOCITY]);
					}
				}
				
				p[0]/=size-1-n;
				p[1]/=size-1-n;
			}
			
			p[0]-=Vector2.getUX(R.i[o + Boid.I_VEC2_VELOCITY]);
			p[1]-=Vector2.getUY(R.i[o + Boid.I_VEC2_VELOCITY]);
			p[0]/=8.0f;
			p[1]/=8.0f;
			return p;
		}
		catch(Exception e)
		{
			System.out.println("Found in Boid Rule 3");
		}
		
		 
		return p;
	}
	
	/**
	 * sets the dance preference
	 * @param o
	 * @param dance - The type of dance, can be VERTICAL, HORIZONTAL or CIRCULAR
	 * @param probability - a number between 0 to 100
	 */
//#ifdef DBG
//#	public static void setDancePref(int o, int dance, int probability)
//#	{
//#		 
//#		
//#		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
//#		{
//#			int ft = SubordinateFish.getFishTemplate(o);
//#			FishTemplate.setDancePref(ft, dance, probability);
//#		}
//#	}
//#endif
	
	/**
	 * calculates the probability of dancing
	 * @param o
	 * @param dance - The type of dance, can be VERTICAL, HORIZONTAL or CIRCULAR
	 * @return true, if it likes it, false, if it doesn't
	 */
	public static boolean getDancePref(int o, int dance)
	{
		 
		int rand = MathUtil.nextInt(100);
		
		int danceProb = 0;
		
		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
		{
			int ft = SubordinateFish.getFishTemplate(o);
			danceProb = FishTemplate.getDancePref(ft, dance);
		}
		
		if(rand > 0 && rand < danceProb)
			return true;
		
		return false;
	}
	
	/**
	 * gets the dance probability
	 * 
	 */
//#ifdef DBG
//#	public static int getDanceProb(int o, int dance)
//#	{
//#		 
//#		
//#		if(getRTTI(o) == Boid.RTTI_SUBORDINATEFISH)
//#		{
//#			int ft = SubordinateFish.getFishTemplate(o);
//#			return FishTemplate.getDancePref(ft, dance);
//#		}
//#		
//#		return 0;
//#	}
//#endif
	/**
	 * Find the closest shelter.
	 * 
	 * @param o
	 * @param distance
	 * @return a reference to the closest waypoint
	 */
	public static int findCover(int o, int distance)
	{
		 
		
		int index= 0;
		float minmax = 0.0f;
		
		//int w = Array.getElement(R.i[o + Boid.I_VEC_WAYPOINTS], 0);
		SortedList.resetCursor(R.i[o + Boid.I_VEC_WAYPOINTS]);
		
		int w = SortedList.nextObj(R.i[o+Boid.I_VEC_WAYPOINTS]);
		index = w;
		
		minmax = Boid.getDistanceBetweenBoids(o, WayPoint.getPosition(w));
		
		//for(int i = 1; i < Array.size(R.i[o + Boid.I_VEC_WAYPOINTS]); i++)
		for(int i = 1; i < SortedList.size(R.i[o+Boid.I_VEC_WAYPOINTS]); i++)
		{
			w = SortedList.nextObj(R.i[o+Boid.I_VEC_WAYPOINTS]);//Array.getElement(R.i[o + Boid.I_VEC_WAYPOINTS], i);
			
			float d = Boid.getDistanceBetweenBoids(o, WayPoint.getPosition(w));
		
			if(distance == CLOSE_COVER)
			{
				if(d < minmax)
				{
					minmax = d;
					index = w;
				}
			}
			else
			{
				if(d > minmax)
				{
					minmax = d;
					index = w;
				}
			}
		}
		
		 
		return index;
	}
	
	/**
	 * gets the RTTI
	 * @param o
	 * @return
	 */
	public static int getRTTI(int o)
	{
		 
		int result = R.i[o + I_RTTI];
		return result;
	}
	
//#ifdef DBG
//#	public static void debugPaint(int o, Graphics g)
//#	{
//#		 
//#		switch(R.i[o + I_RTTI])
//#		{
//#		case RTTI_SUBORDINATEFISH:
//#			
//#			int x = Sprite.getRefPixelX(SubordinateFish.getSprite(o));
//#			int y = Sprite.getRefPixelY(SubordinateFish.getSprite(o));
//#			SubordinateFish.debugPaint(o, g, x, y);
//#			break;
//#		}
//#	}
//#endif
	
//#ifdef DBG
//#	public static void debugPoint(int o, Graphics g)
//#	{
//#		 
//#		switch(R.i[o + I_RTTI])
//#		{
//#		case RTTI_SUBORDINATEFISH:
//#			SubordinateFish.debugPoint(o, g);
//#			break;
//#		case RTTI_LEADERFISH:
//#			LeaderFish.debugPoint(o, g);
//#			break;
//#		}
//#	}
//#endif
	
//#ifdef DBG
//#	public static void debugToXML(int o)
//#	{
//#		 
//#		switch(R.i[o + I_RTTI])
//#		{
//#		case RTTI_SUBORDINATEFISH:
//#			SubordinateFish.debugToXML(o, FourCC.make('f', 'f', 'i', 's'));
//#			break;
//#		case RTTI_LEADERFISH:
//#			LeaderFish.debugToXML(o, FourCC.make('b', 'g', 'r', 'p'));
//#			break;
//#		}
//#	}
//#endif

//#ifdef DBG
//#	public static void debugPrint(int o)
//#	{
//#		 
//#		
//#		System.out.println("Boid Address: " + o);
//#		
//#		System.out.println("Boid.I_VEC2_VELOCITY: " + R.i[o + I_VEC2_VELOCITY]);
//#		System.out.println("Boid.I_VEC2_POSITION: " + R.i[o + I_VEC2_POSITION]);
//#		System.out.println("Boid.I_VEC_WAYPOINTS: " + R.i[o + I_VEC_WAYPOINTS]);
//#		System.out.println("Boid.I_VEC_BOIDSGROUP: " + R.i[o + I_VEC_BOIDSGROUP]);
//#		System.out.println("Boid.I_VEC_LASTGROUP: " + R.i[o + I_VEC_LASTGROUP]);
//#		 
//#		System.out.println("Boid.I_RTTI: " + R.i[o + I_RTTI]);
//#		
//#		System.out.println("Boid.I_VEC2_VELOCITY: " + R.i[o + I_VEC2_VELOCITY]);
//#		System.out.println("Boid.I_VEC2_POSITION: " + R.i[o + I_VEC2_POSITION]);
//#		
//#		System.out.println("Boid.I_FLT_ACTIVE1: " + R.f[R.i[o + I_FLT_ACTIVE1]]);
//#		System.out.println("Boid.I_FLT_ACTIVE2: " + R.f[R.i[o + I_FLT_ACTIVE2]]);
//#		System.out.println("Boid.I_FLT_ACTIVE3: " + R.f[R.i[o + I_FLT_ACTIVE3]]);
//#		
//#		System.out.println("Boid.I_AM_DEAD: " + R.i[o + I_AM_DEAD]);
//#		
//#		System.out.println("Boid.I_VALUE: " + R.i[o + I_VALUE]);
//#		
//#		System.out.println("Boid.I_LEVEL: " + R.i[o + I_LEVEL]);
//#	}
//#endif
}
